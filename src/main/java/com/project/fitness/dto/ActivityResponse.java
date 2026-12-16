/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.project.fitness.dto;

import com.project.fitness.model.ActivityType;
import java.time.LocalDateTime;
import java.util.Map;
import lombok.Generated;

public class ActivityResponse {
    private String id;
    private Map<String, Object> additionalMetrics;
    private ActivityType type;
    private String user;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ActivityResponse)) {
            return false;
        }
        ActivityResponse other = (ActivityResponse)o;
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
        String this$user = this.getUser();
        String other$user = other.getUser();
        if (this$user == null ? other$user != null : !this$user.equals(other$user)) {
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
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ActivityResponse;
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
        String $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : $user.hashCode());
        LocalDateTime $startTime = this.getStartTime();
        result = result * 59 + ($startTime == null ? 43 : ((Object)$startTime).hashCode());
        LocalDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        LocalDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ActivityResponse(id=" + this.getId() + ", additionalMetrics=" + String.valueOf(this.getAdditionalMetrics()) + ", type=" + String.valueOf((Object)this.getType()) + ", user=" + this.getUser() + ", duration=" + this.getDuration() + ", caloriesBurned=" + this.getCaloriesBurned() + ", startTime=" + String.valueOf(this.getStartTime()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public ActivityResponse() {
    }

    @Generated
    public ActivityResponse(String id, Map<String, Object> additionalMetrics, ActivityType type, String user, Integer duration, Integer caloriesBurned, LocalDateTime startTime, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.additionalMetrics = additionalMetrics;
        this.type = type;
        this.user = user;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.startTime = startTime;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
