package com.virusan.shop.shop_item_project.Controller;

import com.virusan.shop.shop_item_project.repository.UserRepository;
import com.virusan.shop.shop_item_project.Entity.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("http://localhost:3000")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AppUser user) {

        AppUser dbUser = (AppUser) userRepo.findByUsername(user.getUsername());

        if (dbUser == null) {
            return ResponseEntity.status(401).body("User not found");
        }

        if (!dbUser.getPassword().equals(user.getPassword())) {
            return ResponseEntity.status(401).body("Wrong password");
        }

        return ResponseEntity.ok(dbUser); // success
    }
    // === Optional: Sign Up ===
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AppUser user) {

        if(userRepo.findByUsername(user.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username already exists!");
        }

        userRepo.save(user); // save new user
        return ResponseEntity.ok("User registered successfully!");
    }
}