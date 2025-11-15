package md.asigurari.backoffice.controller;

import java.util.UUID;

import lombok.RequiredArgsConstructor;
import md.asigurari.backoffice.dto.UserSearchCriteria;
import md.asigurari.backoffice.entity.User;
import md.asigurari.backoffice.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public Page<User> list(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "20") int limit) {
        return userService.findAll(page, limit);
    }

    @GetMapping("/{id}")
    public User get(@PathVariable UUID id) {
        return userService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable UUID id, @RequestBody User user) {
        return userService.update(id, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        userService.delete(id);
    }

    @GetMapping("/search")
    public Page<User> search(@RequestParam(required = false) String username,
                             @RequestParam(required = false) String email,
                             @RequestParam(required = false) String lastName,
                             @RequestParam(required = false) String firstName,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "20") int limit) {
        UserSearchCriteria criteria = UserSearchCriteria.builder()
                .username(username)
                .email(email)
                .lastName(lastName)
                .firstName(firstName)
                .build();
        return userService.search(criteria, page, limit);
    }
}
