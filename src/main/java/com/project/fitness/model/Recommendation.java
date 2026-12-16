/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.ForeignKey
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.JdbcTypeCode
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.project.fitness.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
public class Recommendation {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private String id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false, foreignKey=@ForeignKey(name="fk_recommendation_user"))
    @JsonIgnore
    private User user;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="activity_id", nullable=false, foreignKey=@ForeignKey(name="fk_recommendation_activity"))
    @JsonIgnore
    private Activity activity;
    private String type;
    @Column(length=2000)
    private String recommendation;
    @JdbcTypeCode(value=3001)
    @Column(columnDefinition="json")
    private List<String> improvements;
    @JdbcTypeCode(value=3001)
    @Column(columnDefinition="json")
    private List<String> suggestions;
    @JdbcTypeCode(value=3001)
    @Column(columnDefinition="json")
    private List<String> safety;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Generated
    public static RecommendationBuilder builder() {
        return new RecommendationBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public User getUser() {
        return this.user;
    }

    @Generated
    public Activity getActivity() {
        return this.activity;
    }

    @Generated
    public String getType() {
        return this.type;
    }

    @Generated
    public String getRecommendation() {
        return this.recommendation;
    }

    @Generated
    public List<String> getImprovements() {
        return this.improvements;
    }

    @Generated
    public List<String> getSuggestions() {
        return this.suggestions;
    }

    @Generated
    public List<String> getSafety() {
        return this.safety;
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
    public void setId(String id) {
        this.id = id;
    }

    @Generated
    public void setUser(User user) {
        this.user = user;
    }

    @Generated
    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Generated
    public void setType(String type) {
        this.type = type;
    }

    @Generated
    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    @Generated
    public void setImprovements(List<String> improvements) {
        this.improvements = improvements;
    }

    @Generated
    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }

    @Generated
    public void setSafety(List<String> safety) {
        this.safety = safety;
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Recommendation)) {
            return false;
        }
        Recommendation other = (Recommendation)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        User this$user = this.getUser();
        User other$user = other.getUser();
        if (this$user == null ? other$user != null : !((Object)this$user).equals(other$user)) {
            return false;
        }
        Activity this$activity = this.getActivity();
        Activity other$activity = other.getActivity();
        if (this$activity == null ? other$activity != null : !((Object)this$activity).equals(other$activity)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$recommendation = this.getRecommendation();
        String other$recommendation = other.getRecommendation();
        if (this$recommendation == null ? other$recommendation != null : !this$recommendation.equals(other$recommendation)) {
            return false;
        }
        List<String> this$improvements = this.getImprovements();
        List<String> other$improvements = other.getImprovements();
        if (this$improvements == null ? other$improvements != null : !((Object)this$improvements).equals(other$improvements)) {
            return false;
        }
        List<String> this$suggestions = this.getSuggestions();
        List<String> other$suggestions = other.getSuggestions();
        if (this$suggestions == null ? other$suggestions != null : !((Object)this$suggestions).equals(other$suggestions)) {
            return false;
        }
        List<String> this$safety = this.getSafety();
        List<String> other$safety = other.getSafety();
        if (this$safety == null ? other$safety != null : !((Object)this$safety).equals(other$safety)) {
            return false;
        }
        LocalDateTime this$createdAt = this.getCreatedAt();
        LocalDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        LocalDateTime this$updatedAt = this.getUpdatedAt();
        LocalDateTime other$updatedAt = other.getUpdatedAt();
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Recommendation;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        User $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : ((Object)$user).hashCode());
        Activity $activity = this.getActivity();
        result = result * 59 + ($activity == null ? 43 : ((Object)$activity).hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $recommendation = this.getRecommendation();
        result = result * 59 + ($recommendation == null ? 43 : $recommendation.hashCode());
        List<String> $improvements = this.getImprovements();
        result = result * 59 + ($improvements == null ? 43 : ((Object)$improvements).hashCode());
        List<String> $suggestions = this.getSuggestions();
        result = result * 59 + ($suggestions == null ? 43 : ((Object)$suggestions).hashCode());
        List<String> $safety = this.getSafety();
        result = result * 59 + ($safety == null ? 43 : ((Object)$safety).hashCode());
        LocalDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        LocalDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "Recommendation(id=" + this.getId() + ", user=" + String.valueOf(this.getUser()) + ", activity=" + String.valueOf(this.getActivity()) + ", type=" + this.getType() + ", recommendation=" + this.getRecommendation() + ", improvements=" + String.valueOf(this.getImprovements()) + ", suggestions=" + String.valueOf(this.getSuggestions()) + ", safety=" + String.valueOf(this.getSafety()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public Recommendation() {
    }

    @Generated
    public Recommendation(String id, User user, Activity activity, String type, String recommendation, List<String> improvements, List<String> suggestions, List<String> safety, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.user = user;
        this.activity = activity;
        this.type = type;
        this.recommendation = recommendation;
        this.improvements = improvements;
        this.suggestions = suggestions;
        this.safety = safety;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class RecommendationBuilder {
        @Generated
        private String id;
        @Generated
        private User user;
        @Generated
        private Activity activity;
        @Generated
        private String type;
        @Generated
        private String recommendation;
        @Generated
        private List<String> improvements;
        @Generated
        private List<String> suggestions;
        @Generated
        private List<String> safety;
        @Generated
        private LocalDateTime createdAt;
        @Generated
        private LocalDateTime updatedAt;

        @Generated
        RecommendationBuilder() {
        }

        @Generated
        public RecommendationBuilder id(String id) {
            this.id = id;
            return this;
        }

        @JsonIgnore
        @Generated
        public RecommendationBuilder user(User user) {
            this.user = user;
            return this;
        }

        @JsonIgnore
        @Generated
        public RecommendationBuilder activity(Activity activity) {
            this.activity = activity;
            return this;
        }

        @Generated
        public RecommendationBuilder type(String type) {
            this.type = type;
            return this;
        }

        @Generated
        public RecommendationBuilder recommendation(String recommendation) {
            this.recommendation = recommendation;
            return this;
        }

        @Generated
        public RecommendationBuilder improvements(List<String> improvements) {
            this.improvements = improvements;
            return this;
        }

        @Generated
        public RecommendationBuilder suggestions(List<String> suggestions) {
            this.suggestions = suggestions;
            return this;
        }

        @Generated
        public RecommendationBuilder safety(List<String> safety) {
            this.safety = safety;
            return this;
        }

        @Generated
        public RecommendationBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public RecommendationBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public Recommendation build() {
            return new Recommendation(this.id, this.user, this.activity, this.type, this.recommendation, this.improvements, this.suggestions, this.safety, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "Recommendation.RecommendationBuilder(id=" + this.id + ", user=" + String.valueOf(this.user) + ", activity=" + String.valueOf(this.activity) + ", type=" + this.type + ", recommendation=" + this.recommendation + ", improvements=" + String.valueOf(this.improvements) + ", suggestions=" + String.valueOf(this.suggestions) + ", safety=" + String.valueOf(this.safety) + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}
