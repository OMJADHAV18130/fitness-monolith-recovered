/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.Size
 *  lombok.Generated
 */
package com.project.fitness.dto;

import com.project.fitness.model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Generated;

public class RequestRegister {
    @NotBlank(message="Email is Required")
    @Email(message="Invalid Email")
    private @NotBlank(message="Email is Required") @Email(message="Invalid Email") String email;
    @NotBlank(message="Password in Required")
    @Size(min=6, max=10, message="Password Length should be between 6 to 10")
    private @NotBlank(message="Password in Required") @Size(min=6, max=10, message="Password Length should be between 6 to 10") String password;
    private String firstName;
    private String lastName;
    private UserRole role;

    @Generated
    public static RequestRegisterBuilder builder() {
        return new RequestRegisterBuilder();
    }

    @Generated
    public String getEmail() {
        return this.email;
    }

    @Generated
    public String getPassword() {
        return this.password;
    }

    @Generated
    public String getFirstName() {
        return this.firstName;
    }

    @Generated
    public String getLastName() {
        return this.lastName;
    }

    @Generated
    public UserRole getRole() {
        return this.role;
    }

    @Generated
    public void setEmail(String email) {
        this.email = email;
    }

    @Generated
    public void setPassword(String password) {
        this.password = password;
    }

    @Generated
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Generated
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Generated
    public void setRole(UserRole role) {
        this.role = role;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RequestRegister)) {
            return false;
        }
        RequestRegister other = (RequestRegister)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$firstName = this.getFirstName();
        String other$firstName = other.getFirstName();
        if (this$firstName == null ? other$firstName != null : !this$firstName.equals(other$firstName)) {
            return false;
        }
        String this$lastName = this.getLastName();
        String other$lastName = other.getLastName();
        if (this$lastName == null ? other$lastName != null : !this$lastName.equals(other$lastName)) {
            return false;
        }
        UserRole this$role = this.getRole();
        UserRole other$role = other.getRole();
        return !(this$role == null ? other$role != null : !((Object)((Object)this$role)).equals((Object)other$role));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof RequestRegister;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $firstName = this.getFirstName();
        result = result * 59 + ($firstName == null ? 43 : $firstName.hashCode());
        String $lastName = this.getLastName();
        result = result * 59 + ($lastName == null ? 43 : $lastName.hashCode());
        UserRole $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : ((Object)((Object)$role)).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "RequestRegister(email=" + this.getEmail() + ", password=" + this.getPassword() + ", firstName=" + this.getFirstName() + ", lastName=" + this.getLastName() + ", role=" + String.valueOf((Object)this.getRole()) + ")";
    }

    @Generated
    public RequestRegister() {
    }

    @Generated
    public RequestRegister(String email, String password, String firstName, String lastName, UserRole role) {
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }

    @Generated
    public static class RequestRegisterBuilder {
        @Generated
        private String email;
        @Generated
        private String password;
        @Generated
        private String firstName;
        @Generated
        private String lastName;
        @Generated
        private UserRole role;

        @Generated
        RequestRegisterBuilder() {
        }

        @Generated
        public RequestRegisterBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Generated
        public RequestRegisterBuilder password(String password) {
            this.password = password;
            return this;
        }

        @Generated
        public RequestRegisterBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        @Generated
        public RequestRegisterBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        @Generated
        public RequestRegisterBuilder role(UserRole role) {
            this.role = role;
            return this;
        }

        @Generated
        public RequestRegister build() {
            return new RequestRegister(this.email, this.password, this.firstName, this.lastName, this.role);
        }

        @Generated
        public String toString() {
            return "RequestRegister.RequestRegisterBuilder(email=" + this.email + ", password=" + this.password + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", role=" + String.valueOf((Object)this.role) + ")";
        }
    }
}
