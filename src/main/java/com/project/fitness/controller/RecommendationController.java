/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.project.fitness.controller;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Recommendation;
import com.project.fitness.service.RecommendationService;
import java.util.List;
import lombok.Generated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/recommendation"})
public class RecommendationController {
    private final RecommendationService recommendationService;

    @PostMapping(value={"/generate"})
    public ResponseEntity<Recommendation> generateRecommendation(@RequestBody RecommendationRequest request) {
        Recommendation recommendation = this.recommendationService.generateRecommendation(request);
        return ResponseEntity.ok(recommendation);
    }

    @GetMapping(value={"/user/{userId}"})
    public ResponseEntity<List<Recommendation>> getRecommendations(@PathVariable String userId) {
        List<Recommendation> recommendations = this.recommendationService.getRecommendationByUser(userId);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping(value={"/activity/{activityId}"})
    public ResponseEntity<List<Recommendation>> getActivity(@PathVariable String activityId) {
        List<Recommendation> recommendations = this.recommendationService.getRecommendationByActivity(activityId);
        return ResponseEntity.ok(recommendations);
    }

    @Generated
    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }
}
