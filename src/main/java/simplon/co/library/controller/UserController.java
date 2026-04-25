package simplon.co.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import simplon.co.library.config.MyAppConfig;
import simplon.co.library.model.User;
import simplon.co.library.model.UserBook;
import simplon.co.library.service.UserService;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private MyAppConfig myAppConfig;

    @GetMapping
    public Iterable<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Optional<User> getUser(@PathVariable UUID id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PatchMapping("/{id}")
    public User updateUser(@PathVariable UUID id) {
        User user = userService.getUserById(id).orElseThrow(() -> new RuntimeException("Aucun utilisateur trouvé"));
        user.setPassword(myAppConfig.passwordEncoder().encode(user.getPassword()));
        return userService.saveUser(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
    }
}
