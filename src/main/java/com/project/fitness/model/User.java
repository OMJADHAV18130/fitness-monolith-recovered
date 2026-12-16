/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  jakarta.persistence.CascadeType
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.OneToMany
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.project.fitness.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.UserRole;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="fitness-user")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private String id;
    @Column(unique=true)
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    @Enumerated
    private UserRole role = UserRole.USER;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy="user", cascade={CascadeType.ALL}, orphanRemoval=true)
    @JsonIgnore
    private List<Activity> activities = new ArrayList<Activity>();
    @OneToMany(mappedBy="user", cascade={CascadeType.ALL}, orphanRemoval=true)
    @JsonIgnore
    private List<Recommendation> recommendations = new ArrayList<Recommendation>();

    @Generated
    public static UserBuilder builder() {
        return new UserBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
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
    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Generated
    public List<Activity> getActivities() {
        return this.activities;
    }

    @Generated
    public List<Recommendation> getRecommendations() {
        return this.recommendations;
    }

    @Generated
    public void setId(String id) {
        this.id = id;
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
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Generated
    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    @Generated
    public void setRecommendations(List<Recommendation> recommendations) {
        this.recommendations = recommendations;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        User other = (User)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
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
        if (this$role == null ? other$role != null : !((Object)((Object)this$role)).equals((Object)other$role)) {
            return false;
        }
        LocalDateTime this$createdAt = this.getCreatedAt();
        LocalDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        LocalDateTime this$updatedAt = this.getUpdatedAt();
        LocalDateTime other$updatedAt = other.getUpdatedAt();
        if (this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt)) {
            return false;
        }
        List<Activity> this$activities = this.getActivities();
        List<Activity> other$activities = other.getActivities();
        if (this$activities == null ? other$activities != null : !((Object)this$activities).equals(other$activities)) {
            return false;
        }
        List<Recommendation> this$recommendations = this.getRecommendations();
        List<Recommendation> other$recommendations = other.getRecommendations();
        return !(this$recommendations == null ? other$recommendations != null : !((Object)this$recommendations).equals(other$recommendations));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof User;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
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
        LocalDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        LocalDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        List<Activity> $activities = this.getActivities();
        result = result * 59 + ($activities == null ? 43 : ((Object)$activities).hashCode());
        List<Recommendation> $recommendations = this.getRecommendations();
        result = result * 59 + ($recommendations == null ? 43 : ((Object)$recommendations).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "User(id=" + this.getId() + ", email=" + this.getEmail() + ", password=" + this.getPassword() + ", firstName=" + this.getFirstName() + ", lastName=" + this.getLastName() + ", role=" + String.valueOf((Object)this.getRole()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ", activities=" + String.valueOf(this.getActivities()) + ", recommendations=" + String.valueOf(this.getRecommendations()) + ")";
    }

    @Generated
    public User() {
    }

    @Generated
    public User(String id, String email, String password, String firstName, String lastName, UserRole role, LocalDateTime createdAt, LocalDateTime updatedAt, List<Activity> activities, List<Recommendation> recommendations) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.activities = activities;
        this.recommendations = recommendations;
    }

    @Generated
    public static class UserBuilder {
        @Generated
        private String id;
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
        private LocalDateTime createdAt;
        @Generated
        private LocalDateTime updatedAt;
        @Generated
        private List<Activity> activities;
        @Generated
        private List<Recommendation> recommendations;

        @Generated
        UserBuilder() {
        }

        @Generated
        public UserBuilder id(String id) {
            this.id = id;
            return this;
        }

        @Generated
        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Generated
        public UserBuilder password(String password) {
            this.password = password;
            return this;
        }

        @Generated
        public UserBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        @Generated
        public UserBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        @Generated
        public UserBuilder role(UserRole role) {
            this.role = role;
            return this;
        }

        @Generated
        public UserBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public UserBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @JsonIgnore
        @Generated
        public UserBuilder activities(List<Activity> activities) {
            this.activities = activities;
            return this;
        }

        @JsonIgnore
        @Generated
        public UserBuilder recommendations(List<Recommendation> recommendations) {
            this.recommendations = recommendations;
            return this;
        }

        @Generated
        public User build() {
            return new User(this.id, this.email, this.password, this.firstName, this.lastName, this.role, this.createdAt, this.updatedAt, this.activities, this.recommendations);
        }

        @Generated
        public String toString() {
            return "User.UserBuilder(id=" + this.id + ", email=" + this.email + ", password=" + this.password + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", role=" + String.valueOf((Object)this.role) + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ", activities=" + String.valueOf(this.activities) + ", recommendations=" + String.valueOf(this.recommendations) + ")";
        }
    }
}
