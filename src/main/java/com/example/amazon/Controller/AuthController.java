package com.example.amazon.Controller;

import com.example.amazon.Entity.User;
import com.example.amazon.Service.UserService;
import com.example.amazon.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User dbUser = userService.findByEmail(user.getEmail());

        if (dbUser != null && passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {

            String token = jwtUtil.generateToken(dbUser.getEmail());

            return ResponseEntity.ok(
                    Map.of(
                            "token", token,
                            "userId", dbUser.getId(),
                            "name", dbUser.getName(),
                            "email", dbUser.getEmail(),
                            "role", dbUser.getRole()
                    )
            );

        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials");
        }
    }
}