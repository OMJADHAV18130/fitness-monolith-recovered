/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.springframework.stereotype.Service
 */
package com.project.fitness.service;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final RecommendationRepository recommendationRepository;

    public Recommendation generateRecommendation(RecommendationRequest request) {
        User user = (User)this.userRepository.findById(request.getUserId()).get();
        Activity activity = (Activity)this.activityRepository.findById(request.getActivityId()).get();
        Recommendation recommendation = Recommendation.builder().user(user).activity(activity).improvements(request.getImprovements()).suggestions(request.getSuggestions()).safety(request.getSafety()).build();
        return (Recommendation)this.recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getRecommendationByUser(String userId) {
        List<Recommendation> recommendation = this.recommendationRepository.findByUserId(userId);
        return recommendation.stream().collect(Collectors.toList());
    }

    public List<Recommendation> getRecommendationByActivity(String activityId) {
        List<Recommendation> recommendation = this.recommendationRepository.findByActivityId(activityId);
        return recommendation.stream().collect(Collectors.toList());
    }

    @Generated
    public RecommendationService(UserRepository userRepository, ActivityRepository activityRepository, RecommendationRepository recommendationRepository) {
        this.userRepository = userRepository;
        this.activityRepository = activityRepository;
        this.recommendationRepository = recommendationRepository;
    }
}
