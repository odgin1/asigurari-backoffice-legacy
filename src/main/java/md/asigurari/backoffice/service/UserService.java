package md.asigurari.backoffice.service;

import lombok.RequiredArgsConstructor;
import md.asigurari.backoffice.entity.User;
import md.asigurari.backoffice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;

    public List<User> findAll() {
        return repo.findAll();
    }

    @Transactional
    public User save(User u) {
        if (repo.existsByEmail(u.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + u.getEmail());
        }
        return repo.save(u);
    }
}
