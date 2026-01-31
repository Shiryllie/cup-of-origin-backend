package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.User;
import nl.novi.cupoforiginapi.repository.UserRepository;
import nl.novi.cupoforiginapi.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String email = body.get("email");
        String password = body.get("password");

        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Email already exists");
            return ResponseEntity.badRequest().body(error);
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password)); // ✅ encrypt password
        user.setRole("USER");

        userRepository.save(user);

        Map<String, String> resp = new HashMap<>();
        resp.put("message", "User registered successfully");
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty() || !passwordEncoder.matches(password, userOpt.get().getPassword())) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Invalid email or password");
            return ResponseEntity.status(401).body(error);
        }

        User user = userOpt.get();
        String token = JwtUtil.generateToken(user.getEmail(), user.getRole());

        Map<String, String> resp = new HashMap<>();
        resp.put("token", token);
        resp.put("name", user.getName());
        resp.put("role", user.getRole());

        return ResponseEntity.ok(resp);
    }
}