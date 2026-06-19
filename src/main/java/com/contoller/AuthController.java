package com.contoller;

import com.model.User;
import com.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user){
   authService.register(user);
        return  ResponseEntity.status( HttpStatus.CREATED).body("User registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String,String> request){
        String email= request.get("email");
        String password = request.get("password");
        String token =authService.login(email,password);
        return ResponseEntity.ok(token);
    }
}
