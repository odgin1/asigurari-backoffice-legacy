package md.asigurari.backoffice.controller;

import lombok.RequiredArgsConstructor;
import md.asigurari.backoffice.entity.User;
import md.asigurari.backoffice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public List<User> all() {
        return userService.findAll();
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return userService.save(user);
    }
}