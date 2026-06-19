package com.service;

import com.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {
    void register(User user);
    String login(String email, String password );

}
