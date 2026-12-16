/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.project.fitness.dto;

import com.project.fitness.model.ActivityType;
import java.util.Map;
import lombok.Generated;

public class ActivityRequest {
    private Map<String, Object> additionalMetrics;
    private ActivityType type;
    private String user;
    private Integer duration;
    private Integer caloriesBurned;

    @Generated
    public static ActivityRequestBuilder builder() {
        return new ActivityRequestBuilder();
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
    public String getUser() {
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
    public void setAdditionalMetrics(Map<String, Object> additionalMetrics) {
        this.additionalMetrics = additionalMetrics;
    }

    @Generated
    public void setType(ActivityType type) {
        this.type = type;
    }

    @Generated
    public void setUser(String user) {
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ActivityRequest)) {
            return false;
        }
        ActivityRequest other = (ActivityRequest)o;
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
        String this$user = this.getUser();
        String other$user = other.getUser();
        return !(this$user == null ? other$user != null : !this$user.equals(other$user));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ActivityRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $duration = this.getDuration();
        result = result * 59 + ($duration == null ? 43 : ((Object)$duration).hashCode());
        Integer $caloriesBurned = this.getCaloriesBurned();
        result = result * 59 + ($caloriesBurned == null ? 43 : ((Object)$caloriesBurned).hashCode());
        Map<String, Object> $additionalMetrics = this.getAdditionalMetrics();
        result = result * 59 + ($additionalMetrics == null ? 43 : ((Object)$additionalMetrics).hashCode());
        ActivityType $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)((Object)$type)).hashCode());
        String $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : $user.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ActivityRequest(additionalMetrics=" + String.valueOf(this.getAdditionalMetrics()) + ", type=" + String.valueOf((Object)this.getType()) + ", user=" + this.getUser() + ", duration=" + this.getDuration() + ", caloriesBurned=" + this.getCaloriesBurned() + ")";
    }

    @Generated
    public ActivityRequest() {
    }

    @Generated
    public ActivityRequest(Map<String, Object> additionalMetrics, ActivityType type, String user, Integer duration, Integer caloriesBurned) {
        this.additionalMetrics = additionalMetrics;
        this.type = type;
        this.user = user;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    @Generated
    public static class ActivityRequestBuilder {
        @Generated
        private Map<String, Object> additionalMetrics;
        @Generated
        private ActivityType type;
        @Generated
        private String user;
        @Generated
        private Integer duration;
        @Generated
        private Integer caloriesBurned;

        @Generated
        ActivityRequestBuilder() {
        }

        @Generated
        public ActivityRequestBuilder additionalMetrics(Map<String, Object> additionalMetrics) {
            this.additionalMetrics = additionalMetrics;
            return this;
        }

        @Generated
        public ActivityRequestBuilder type(ActivityType type) {
            this.type = type;
            return this;
        }

        @Generated
        public ActivityRequestBuilder user(String user) {
            this.user = user;
            return this;
        }

        @Generated
        public ActivityRequestBuilder duration(Integer duration) {
            this.duration = duration;
            return this;
        }

        @Generated
        public ActivityRequestBuilder caloriesBurned(Integer caloriesBurned) {
            this.caloriesBurned = caloriesBurned;
            return this;
        }

        @Generated
        public ActivityRequest build() {
            return new ActivityRequest(this.additionalMetrics, this.type, this.user, this.duration, this.caloriesBurned);
        }

        @Generated
        public String toString() {
            return "ActivityRequest.ActivityRequestBuilder(additionalMetrics=" + String.valueOf(this.additionalMetrics) + ", type=" + String.valueOf((Object)this.type) + ", user=" + this.user + ", duration=" + this.duration + ", caloriesBurned=" + this.caloriesBurned + ")";
        }
    }
}
