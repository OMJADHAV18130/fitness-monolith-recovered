/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  jakarta.persistence.CascadeType
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.ForeignKey
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.OneToMany
 *  lombok.Generated
 *  org.hibernate.annotations.Changelog$Timestamp
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.JdbcTypeCode
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.project.fitness.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.fitness.model.ActivityType;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import org.hibernate.annotations.Changelog;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
public class Activity {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private String id;
    @JdbcTypeCode(value=3001)
    @Column(columnDefinition="json")
    private Map<String, Object> additionalMetrics;
    @Enumerated(value=EnumType.STRING)
    private ActivityType type;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false, foreignKey=@ForeignKey(name="fk_activity_user"))
    @JsonIgnore
    private User user;
    private Integer duration;
    private Integer caloriesBurned;
    @Changelog.Timestamp
    private LocalDateTime startTime;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy="activity", cascade={CascadeType.ALL}, orphanRemoval=true)
    @JsonIgnore
    private List<Recommendation> recommendations = new ArrayList<Recommendation>();

    @Generated
    public static ActivityBuilder builder() {
        return new ActivityBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public Map<String, Object> getAdditionalMetrics() {
        return this.additionalMetrics;
    }

    @Generated
    public ActivityType getType() {
        return this.type;
    }

    @Generated
    public User getUser() {
        return this.user;
    }

    @Generated
    public Integer getDuration() {
        return this.duration;
    }

    @Generated
    public Integer getCaloriesBurned() {
        return this.caloriesBurned;
    }

    @Generated
    public LocalDateTime getStartTime() {
        return this.startTime;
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
    public List<Recommendation> getRecommendations() {
        return this.recommendations;
    }

    @Generated
    public void setId(String id) {
        this.id = id;
    }

    @Generated
    public void setAdditionalMetrics(Map<String, Object> additionalMetrics) {
        this.additionalMetrics = additionalMetrics;
    }

    @Generated
    public void setType(ActivityType type) {
        this.type = type;
    }

    @Generated
    public void setUser(User user) {
        this.user = user;
    }

    @Generated
    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    @Generated
    public void setCaloriesBurned(Integer caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    @Generated
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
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
    public void setRecommendations(List<Recommendation> recommendations) {
        this.recommendations = recommendations;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Activity)) {
            return false;
        }
        Activity other = (Activity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$duration = this.getDuration();
        Integer other$duration = other.getDuration();
        if (this$duration == null ? other$duration != null : !((Object)this$duration).equals(other$duration)) {
            return false;
        }
        Integer this$caloriesBurned = this.getCaloriesBurned();
        Integer other$caloriesBurned = other.getCaloriesBurned();
        if (this$caloriesBurned == null ? other$caloriesBurned != null : !((Object)this$caloriesBurned).equals(other$caloriesBurned)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        Map<String, Object> this$additionalMetrics = this.getAdditionalMetrics();
        Map<String, Object> other$additionalMetrics = other.getAdditionalMetrics();
        if (this$additionalMetrics == null ? other$additionalMetrics != null : !((Object)this$additionalMetrics).equals(other$additionalMetrics)) {
            return false;
        }
        ActivityType this$type = this.getType();
        ActivityType other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)((Object)this$type)).equals((Object)other$type)) {
            return false;
        }
        User this$user = this.getUser();
        User other$user = other.getUser();
        if (this$user == null ? other$user != null : !((Object)this$user).equals(other$user)) {
            return false;
        }
        LocalDateTime this$startTime = this.getStartTime();
        LocalDateTime other$startTime = other.getStartTime();
        if (this$startTime == null ? other$startTime != null : !((Object)this$startTime).equals(other$startTime)) {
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
        List<Recommendation> this$recommendations = this.getRecommendations();
        List<Recommendation> other$recommendations = other.getRecommendations();
        return !(this$recommendations == null ? other$recommendations != null : !((Object)this$recommendations).equals(other$recommendations));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Activity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $duration = this.getDuration();
        result = result * 59 + ($duration == null ? 43 : ((Object)$duration).hashCode());
        Integer $caloriesBurned = this.getCaloriesBurned();
        result = result * 59 + ($caloriesBurned == null ? 43 : ((Object)$caloriesBurned).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Map<String, Object> $additionalMetrics = this.getAdditionalMetrics();
        result = result * 59 + ($additionalMetrics == null ? 43 : ((Object)$additionalMetrics).hashCode());
        ActivityType $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)((Object)$type)).hashCode());
        User $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : ((Object)$user).hashCode());
        LocalDateTime $startTime = this.getStartTime();
        result = result * 59 + ($startTime == null ? 43 : ((Object)$startTime).hashCode());
        LocalDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        LocalDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        List<Recommendation> $recommendations = this.getRecommendations();
        result = result * 59 + ($recommendations == null ? 43 : ((Object)$recommendations).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "Activity(id=" + this.getId() + ", additionalMetrics=" + String.valueOf(this.getAdditionalMetrics()) + ", type=" + String.valueOf((Object)this.getType()) + ", user=" + String.valueOf(this.getUser()) + ", duration=" + this.getDuration() + ", caloriesBurned=" + this.getCaloriesBurned() + ", startTime=" + String.valueOf(this.getStartTime()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ", recommendations=" + String.valueOf(this.getRecommendations()) + ")";
    }

    @Generated
    public Activity() {
    }

    @Generated
    public Activity(String id, Map<String, Object> additionalMetrics, ActivityType type, User user, Integer duration, Integer caloriesBurned, LocalDateTime startTime, LocalDateTime createdAt, LocalDateTime updatedAt, List<Recommendation> recommendations) {
        this.id = id;
        this.additionalMetrics = additionalMetrics;
        this.type = type;
        this.user = user;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.startTime = startTime;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.recommendations = recommendations;
    }

    @Generated
    public static class ActivityBuilder {
        @Generated
        private String id;
        @Generated
        private Map<String, Object> additionalMetrics;
        @Generated
        private ActivityType type;
        @Generated
        private User user;
        @Generated
        private Integer duration;
        @Generated
        private Integer caloriesBurned;
        @Generated
        private LocalDateTime startTime;
        @Generated
        private LocalDateTime createdAt;
        @Generated
        private LocalDateTime updatedAt;
        @Generated
        private List<Recommendation> recommendations;

        @Generated
        ActivityBuilder() {
        }

        @Generated
        public ActivityBuilder id(String id) {
            this.id = id;
            return this;
        }

        @Generated
        public ActivityBuilder additionalMetrics(Map<String, Object> additionalMetrics) {
            this.additionalMetrics = additionalMetrics;
            return this;
        }

        @Generated
        public ActivityBuilder type(ActivityType type) {
            this.type = type;
            return this;
        }

        @JsonIgnore
        @Generated
        public ActivityBuilder user(User user) {
            this.user = user;
            return this;
        }

        @Generated
        public ActivityBuilder duration(Integer duration) {
            this.duration = duration;
            return this;
        }

        @Generated
        public ActivityBuilder caloriesBurned(Integer caloriesBurned) {
            this.caloriesBurned = caloriesBurned;
            return this;
        }

        @Generated
        public ActivityBuilder startTime(LocalDateTime startTime) {
            this.startTime = startTime;
            return this;
        }

        @Generated
        public ActivityBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ActivityBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @JsonIgnore
        @Generated
        public ActivityBuilder recommendations(List<Recommendation> recommendations) {
            this.recommendations = recommendations;
            return this;
        }

        @Generated
        public Activity build() {
            return new Activity(this.id, this.additionalMetrics, this.type, this.user, this.duration, this.caloriesBurned, this.startTime, this.createdAt, this.updatedAt, this.recommendations);
        }

        @Generated
        public String toString() {
            return "Activity.ActivityBuilder(id=" + this.id + ", additionalMetrics=" + String.valueOf(this.additionalMetrics) + ", type=" + String.valueOf((Object)this.type) + ", user=" + String.valueOf(this.user) + ", duration=" + this.duration + ", caloriesBurned=" + this.caloriesBurned + ", startTime=" + String.valueOf(this.startTime) + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ", recommendations=" + String.valueOf(this.recommendations) + ")";
        }
    }
}
