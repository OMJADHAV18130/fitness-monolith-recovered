/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.security.core.userdetails.User
 *  org.springframework.security.core.userdetails.UserDetails
 *  org.springframework.security.core.userdetails.UserDetailsService
 *  org.springframework.security.core.userdetails.UsernameNotFoundException
 */
package com.project.fitness.security;

import com.project.fitness.repository.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class CustomUserDetailsService
implements UserDetailsService {
    private UserRepository userRepository;

    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        com.project.fitness.model.User user = this.userRepository.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found" + email);
        }
        return User.builder().username(user.getEmail()).password(user.getPassword()).roles(new String[]{user.getRole().name()}).build();
    }
}
