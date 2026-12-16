/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.springframework.stereotype.Service
 */
package com.project.fitness.service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import org.springframework.stereotype.Service;

@Service
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public ActivityResponse createActivity(ActivityRequest activityRequest) {
        User user = (User)this.userRepository.findById(activityRequest.getUser()).orElseThrow(() -> new RuntimeException("User not found"));
        Activity activity = Activity.builder().user(user).additionalMetrics(activityRequest.getAdditionalMetrics()).type(activityRequest.getType()).duration(activityRequest.getDuration()).caloriesBurned(activityRequest.getCaloriesBurned()).build();
        Activity savedActivity = (Activity)this.activityRepository.save(activity);
        return this.mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity savedActivity) {
        ActivityResponse activityResponse = new ActivityResponse();
        activityResponse.setId(savedActivity.getId());
        activityResponse.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
        activityResponse.setType(savedActivity.getType());
        activityResponse.setUser(savedActivity.getUser().getId());
        activityResponse.setDuration(savedActivity.getDuration());
        activityResponse.setCaloriesBurned(savedActivity.getCaloriesBurned());
        activityResponse.setStartTime(savedActivity.getStartTime());
        activityResponse.setCreatedAt(savedActivity.getCreatedAt());
        activityResponse.setUpdatedAt(savedActivity.getUpdatedAt());
        return activityResponse;
    }

    public List<ActivityResponse> getUserActivity(String userId) {
        List<Activity> activityResponse = this.activityRepository.findByUserId(userId);
        return activityResponse.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Generated
    public ActivityService(ActivityRepository activityRepository, UserRepository userRepository) {
        this.activityRepository = activityRepository;
        this.userRepository = userRepository;
    }

    @Generated
    public ActivityRepository getActivityRepository() {
        return this.activityRepository;
    }

    @Generated
    public UserRepository getUserRepository() {
        return this.userRepository;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ActivityService)) {
            return false;
        }
        ActivityService other = (ActivityService)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ActivityRepository this$activityRepository = this.getActivityRepository();
        ActivityRepository other$activityRepository = other.getActivityRepository();
        if (this$activityRepository == null ? other$activityRepository != null : !this$activityRepository.equals(other$activityRepository)) {
            return false;
        }
        UserRepository this$userRepository = this.getUserRepository();
        UserRepository other$userRepository = other.getUserRepository();
        return !(this$userRepository == null ? other$userRepository != null : !this$userRepository.equals(other$userRepository));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ActivityService;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ActivityRepository $activityRepository = this.getActivityRepository();
        result = result * 59 + ($activityRepository == null ? 43 : $activityRepository.hashCode());
        UserRepository $userRepository = this.getUserRepository();
        result = result * 59 + ($userRepository == null ? 43 : $userRepository.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ActivityService(activityRepository=" + String.valueOf(this.getActivityRepository()) + ", userRepository=" + String.valueOf(this.getUserRepository()) + ")";
    }
}
