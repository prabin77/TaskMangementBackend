package com.service;


import com.Security.JwtUtil;
import com.model.User;
import com.repository.CategoryRepository;
import com.repository.TaskRepository;
import com.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements  AuthService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private  final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder= passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void register(User user) {
        User data = convertToEntity(user);
        userRepository.save(data);
    }

    private User convertToEntity(User user) {
        System.out.println("Password received: " + user.getPassword());

        User data = new User();
        data.setUsername(user.getUsername());
        data.setEmail(user.getEmail());
        data.setPassword(passwordEncoder.encode(user.getPassword()));
        data.setCreatedAt(user.getCreatedAt());
        return data;
    }

    @Override
    public String login(String email, String password) {

        Optional<User> userOptional= userRepository.findByEmail(email);
       if(userOptional. isEmpty()){
           throw  new RuntimeException("User not found");
       }
       User user = userOptional.get();
           if ( !passwordEncoder.matches(password, user.getPassword())){
               throw new RuntimeException("Invalid Password");
           }
           return jwtUtil.generateToken(user.getEmail());

    }



    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        System.out.println("Looking for email: " + email); // ← add here

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities("ROLE_USER")
                .build();
    }
}
