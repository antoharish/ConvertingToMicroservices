package com.cts.project.packageservice.controller;

import com.cts.project.packageservice.model.Activity;
import com.cts.project.packageservice.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/packages/activities")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @GetMapping
    public List<Activity> getAllActivities() {
        return activityService.getAllActivities();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Activity> getActivityById(@PathVariable Long id) {
        Optional<Activity> activity = activityService.getActivityById(id);
        return activity.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/package/{travelPackageId}")
    public List<Activity> getActivitiesByTravelPackageId(@PathVariable Long travelPackageId) {
        return activityService.getActivitiesByTravelPackageId(travelPackageId);
    }

    @PostMapping("/package/{travelPackageId}")
    public ResponseEntity<Activity> createActivity(@RequestBody Activity activity, @PathVariable Long travelPackageId) {
        Activity createdActivity = activityService.createActivity(activity, travelPackageId);
        if (createdActivity != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(createdActivity);
        }
        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActivity(@PathVariable Long id) {
        activityService.deleteActivity(id);
        return ResponseEntity.noContent().build();
    }
}