/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  lombok.Generated
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.AuthenticationException
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.project.fitness.controller;

import com.project.fitness.dto.LoginRequest;
import com.project.fitness.dto.LoginResponse;
import com.project.fitness.dto.RequestRegister;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.model.User;
import com.project.fitness.security.JwtUtils;
import com.project.fitness.service.UserService;
import jakarta.validation.Valid;
import lombok.Generated;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/auth"})
public class AuthController {
    private final UserService userService;
    private final JwtUtils jwtUtils;

    @PostMapping(value={"/register"})
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RequestRegister requestRegister) {
        return ResponseEntity.ok(this.userService.register(requestRegister));
    }

    @PostMapping(value={"/login"})
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            User user = this.userService.authenticate(loginRequest);
            String token = this.jwtUtils.generateJwtToken(user.getId(), user.getRole().name());
            return ResponseEntity.ok(new LoginResponse(token, this.userService.mapToResponse(user)));
        }
        catch (AuthenticationException e) {
            e.printStackTrace();
            return ResponseEntity.status((int)401).build();
        }
    }

    @Generated
    public UserService getUserService() {
        return this.userService;
    }

    @Generated
    public JwtUtils getJwtUtils() {
        return this.jwtUtils;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AuthController)) {
            return false;
        }
        AuthController other = (AuthController)o;
        if (!other.canEqual(this)) {
            return false;
        }
        UserService this$userService = this.getUserService();
        UserService other$userService = other.getUserService();
        if (this$userService == null ? other$userService != null : !this$userService.equals(other$userService)) {
            return false;
        }
        JwtUtils this$jwtUtils = this.getJwtUtils();
        JwtUtils other$jwtUtils = other.getJwtUtils();
        return !(this$jwtUtils == null ? other$jwtUtils != null : !this$jwtUtils.equals(other$jwtUtils));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AuthController;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        UserService $userService = this.getUserService();
        result = result * 59 + ($userService == null ? 43 : $userService.hashCode());
        JwtUtils $jwtUtils = this.getJwtUtils();
        result = result * 59 + ($jwtUtils == null ? 43 : $jwtUtils.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "AuthController(userService=" + String.valueOf(this.getUserService()) + ", jwtUtils=" + String.valueOf(this.getJwtUtils()) + ")";
    }

    @Generated
    public AuthController(UserService userService, JwtUtils jwtUtils) {
        this.userService = userService;
        this.jwtUtils = jwtUtils;
    }
}
