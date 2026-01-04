package com.cts.project.packageservice.service;

import com.cts.project.packageservice.model.Activity;
import com.cts.project.packageservice.model.TravelPackage;
import com.cts.project.packageservice.repository.ActivityRepository;
import com.cts.project.packageservice.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private PackageRepository packageRepository;

    public List<Activity> getAllActivities() {
        return activityRepository.findAll();
    }

    public Optional<Activity> getActivityById(Long id) {
        return activityRepository.findById(id);
    }

    public List<Activity> getActivitiesByTravelPackageId(Long travelPackageId) {
        return activityRepository.findByTravelPackageId(travelPackageId);
    }

    public Activity createActivity(Activity activity, Long travelPackageId) {
        Optional<TravelPackage> travelPackage = packageRepository.findById(travelPackageId);
        if (travelPackage.isPresent()) {
            activity.setTravelPackage(travelPackage.get());
            return activityRepository.save(activity);
        }
        return null;
    }

    public void deleteActivity(Long id) {
        activityRepository.deleteById(id);
    }
}