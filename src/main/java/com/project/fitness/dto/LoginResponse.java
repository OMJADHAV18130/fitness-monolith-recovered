/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.project.fitness.dto;

import com.project.fitness.dto.UserResponse;
import lombok.Generated;

public class LoginResponse {
    private String token;
    private UserResponse user;

    @Generated
    public String getToken() {
        return this.token;
    }

    @Generated
    public UserResponse getUser() {
        return this.user;
    }

    @Generated
    public void setToken(String token) {
        this.token = token;
    }

    @Generated
    public void setUser(UserResponse user) {
        this.user = user;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LoginResponse)) {
            return false;
        }
        LoginResponse other = (LoginResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$token = this.getToken();
        String other$token = other.getToken();
        if (this$token == null ? other$token != null : !this$token.equals(other$token)) {
            return false;
        }
        UserResponse this$user = this.getUser();
        UserResponse other$user = other.getUser();
        return !(this$user == null ? other$user != null : !((Object)this$user).equals(other$user));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LoginResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $token = this.getToken();
        result = result * 59 + ($token == null ? 43 : $token.hashCode());
        UserResponse $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : ((Object)$user).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LoginResponse(token=" + this.getToken() + ", user=" + String.valueOf(this.getUser()) + ")";
    }

    @Generated
    public LoginResponse(String token, UserResponse user) {
        this.token = token;
        this.user = user;
    }

    @Generated
    public LoginResponse() {
    }
}
