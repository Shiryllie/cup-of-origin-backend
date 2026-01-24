package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.User;
import nl.novi.cupoforiginapi.service.AuthService;
import nl.novi.cupoforiginapi.repository.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        System.out.println(user);
        return userRepository.save(user);
    }
}
