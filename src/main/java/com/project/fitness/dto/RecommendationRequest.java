/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.project.fitness.dto;

import java.util.List;
import lombok.Generated;

public class RecommendationRequest {
    private String userId;
    private String activityId;
    private List<String> improvements;
    private List<String> suggestions;
    private List<String> safety;

    @Generated
    public static RecommendationRequestBuilder builder() {
        return new RecommendationRequestBuilder();
    }

    @Generated
    public String getUserId() {
        return this.userId;
    }

    @Generated
    public String getActivityId() {
        return this.activityId;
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
    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Generated
    public void setActivityId(String activityId) {
        this.activityId = activityId;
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RecommendationRequest)) {
            return false;
        }
        RecommendationRequest other = (RecommendationRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$userId = this.getUserId();
        String other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) {
            return false;
        }
        String this$activityId = this.getActivityId();
        String other$activityId = other.getActivityId();
        if (this$activityId == null ? other$activityId != null : !this$activityId.equals(other$activityId)) {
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
        return !(this$safety == null ? other$safety != null : !((Object)this$safety).equals(other$safety));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof RecommendationRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        String $activityId = this.getActivityId();
        result = result * 59 + ($activityId == null ? 43 : $activityId.hashCode());
        List<String> $improvements = this.getImprovements();
        result = result * 59 + ($improvements == null ? 43 : ((Object)$improvements).hashCode());
        List<String> $suggestions = this.getSuggestions();
        result = result * 59 + ($suggestions == null ? 43 : ((Object)$suggestions).hashCode());
        List<String> $safety = this.getSafety();
        result = result * 59 + ($safety == null ? 43 : ((Object)$safety).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "RecommendationRequest(userId=" + this.getUserId() + ", activityId=" + this.getActivityId() + ", improvements=" + String.valueOf(this.getImprovements()) + ", suggestions=" + String.valueOf(this.getSuggestions()) + ", safety=" + String.valueOf(this.getSafety()) + ")";
    }

    @Generated
    public RecommendationRequest(String userId, String activityId, List<String> improvements, List<String> suggestions, List<String> safety) {
        this.userId = userId;
        this.activityId = activityId;
        this.improvements = improvements;
        this.suggestions = suggestions;
        this.safety = safety;
    }

    @Generated
    public RecommendationRequest() {
    }

    @Generated
    public static class RecommendationRequestBuilder {
        @Generated
        private String userId;
        @Generated
        private String activityId;
        @Generated
        private List<String> improvements;
        @Generated
        private List<String> suggestions;
        @Generated
        private List<String> safety;

        @Generated
        RecommendationRequestBuilder() {
        }

        @Generated
        public RecommendationRequestBuilder userId(String userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public RecommendationRequestBuilder activityId(String activityId) {
            this.activityId = activityId;
            return this;
        }

        @Generated
        public RecommendationRequestBuilder improvements(List<String> improvements) {
            this.improvements = improvements;
            return this;
        }

        @Generated
        public RecommendationRequestBuilder suggestions(List<String> suggestions) {
            this.suggestions = suggestions;
            return this;
        }

        @Generated
        public RecommendationRequestBuilder safety(List<String> safety) {
            this.safety = safety;
            return this;
        }

        @Generated
        public RecommendationRequest build() {
            return new RecommendationRequest(this.userId, this.activityId, this.improvements, this.suggestions, this.safety);
        }

        @Generated
        public String toString() {
            return "RecommendationRequest.RecommendationRequestBuilder(userId=" + this.userId + ", activityId=" + this.activityId + ", improvements=" + String.valueOf(this.improvements) + ", suggestions=" + String.valueOf(this.suggestions) + ", safety=" + String.valueOf(this.safety) + ")";
        }
    }
}
