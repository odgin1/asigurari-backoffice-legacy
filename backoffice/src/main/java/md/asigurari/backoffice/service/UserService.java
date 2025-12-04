package md.asigurari.backoffice.service;

import java.util.Locale;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import md.asigurari.backoffice.dto.UserSearchCriteria;
import md.asigurari.backoffice.entity.User;
import md.asigurari.backoffice.exception.UserAlreadyExistsException;
import md.asigurari.backoffice.exception.UserNotFoundException;
import md.asigurari.backoffice.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;

    public Page<User> findAll(int page, int size) {
        return repo.findAll(buildPageRequest(page, size));
    }

    public User getById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional
    public User create(User user) {
        ensureUniqueUsername(user.getUsername());
        return repo.save(user);
    }

    @Transactional
    public User update(UUID id, User payload) {
        User existing = getById(id);
        if (StringUtils.hasText(payload.getUsername()) && !existing.getUsername().equalsIgnoreCase(payload.getUsername())) {
            ensureUniqueUsername(payload.getUsername());
        }
        merge(existing, payload);
        return repo.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        User existing = getById(id);
        repo.delete(existing);
    }

    public Page<User> search(UserSearchCriteria criteria, int page, int size) {
        if (criteria == null || criteria.isEmpty()) {
            throw new IllegalArgumentException("At least one search parameter is required");
        }

        Specification<User> spec = Specification.unrestricted();
        if (StringUtils.hasText(criteria.getUsername())) {
            spec = spec.and(likeIgnoreCase("username", criteria.getUsername()));
        }
        if (StringUtils.hasText(criteria.getEmail())) {
            spec = spec.and(likeIgnoreCase("email", criteria.getEmail()));
        }
        if (StringUtils.hasText(criteria.getLastName())) {
            spec = spec.and(likeIgnoreCase("lastName", criteria.getLastName()));
        }
        if (StringUtils.hasText(criteria.getFirstName())) {
            spec = spec.and(likeIgnoreCase("firstName", criteria.getFirstName()));
        }

        return repo.findAll(spec, buildPageRequest(page, size));
    }

    private void ensureUniqueUsername(String username) {
        if (!StringUtils.hasText(username)) {
            throw new IllegalArgumentException("Username is required");
        }
        if (repo.existsByUsernameIgnoreCase(username)) {
            throw new UserAlreadyExistsException(username);
        }
    }

    private void merge(User target, User source) {
        if (source == null) {
            return;
        }
        target.setInternalCode(source.getInternalCode());
        target.setParentInternalCode(source.getParentInternalCode());
        target.setParentUser(source.getParentUser());
        target.setParentFullName(source.getParentFullName());
        if (StringUtils.hasText(source.getUsername())) {
            target.setUsername(source.getUsername());
        }
        target.setEmail(source.getEmail());
        target.setLastName(source.getLastName());
        target.setFirstName(source.getFirstName());
        target.setContractNumber(source.getContractNumber());
    }

    private Pageable buildPageRequest(int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = size <= 0 ? 20 : size;
        return PageRequest.of(safePage, safeSize);
    }

    private Specification<User> likeIgnoreCase(String field, String value) {
        return (root, _, cb) -> cb.like(
                cb.lower(root.get(field)),
                "%" + value.toLowerCase(Locale.ROOT) + "%"
        );
    }
}
