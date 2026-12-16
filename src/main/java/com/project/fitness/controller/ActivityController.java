/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestHeader
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.project.fitness.controller;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.service.ActivityService;
import java.util.List;
import lombok.Generated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/activities"})
public class ActivityController {
    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> createActivity(@RequestBody ActivityRequest activityRequest) {
        return ResponseEntity.ok((ActivityResponse) this.activityService.createActivity(activityRequest));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader(value="X-User-ID") String userId) {
        return ResponseEntity.ok(this.activityService.getUserActivity(userId));
    }

    @Generated
    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @Generated
    public ActivityService getActivityService() {
        return this.activityService;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ActivityController)) {
            return false;
        }
        ActivityController other = (ActivityController)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ActivityService this$activityService = this.getActivityService();
        ActivityService other$activityService = other.getActivityService();
        return !(this$activityService == null ? other$activityService != null : !((Object)this$activityService).equals(other$activityService));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ActivityController;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ActivityService $activityService = this.getActivityService();
        result = result * 59 + ($activityService == null ? 43 : ((Object)$activityService).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ActivityController(activityService=" + String.valueOf(this.getActivityService()) + ")";
    }
}
