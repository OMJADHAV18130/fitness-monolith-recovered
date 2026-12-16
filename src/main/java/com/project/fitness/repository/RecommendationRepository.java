/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 */
package com.project.fitness.repository;

import com.project.fitness.model.Recommendation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecommendationRepository
extends JpaRepository<Recommendation, String> {
    public List<Recommendation> findByUserId(String var1);

    public List<Recommendation> findByActivityId(String var1);
}
