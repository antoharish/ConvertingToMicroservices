package com.cts.project.packageservice.service;

import com.cts.project.packageservice.model.Activity;
import com.cts.project.packageservice.model.Itinerary;
import com.cts.project.packageservice.model.TravelPackage;
import com.cts.project.packageservice.repository.ActivityRepository;
import com.cts.project.packageservice.repository.ItineraryRepository;
import com.cts.project.packageservice.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItineraryService {

    @Autowired
    private ItineraryRepository itineraryRepository;

    @Autowired
    private PackageRepository packageRepository;

    @Autowired
    private ActivityRepository activityRepository;

    public List<Itinerary> getAllItineraries() {
        return itineraryRepository.findAll();
    }

    public Optional<Itinerary> getItineraryById(Long id) {
        return itineraryRepository.findById(id);
    }

    public List<Itinerary> getItinerariesByTravelPackageId(Long travelPackageId) {
        return itineraryRepository.findByTravelPackageId(travelPackageId);
    }

    public Itinerary createItinerary(Itinerary itinerary, Long travelPackageId) {
        Optional<TravelPackage> travelPackage = packageRepository.findById(travelPackageId);
        if (travelPackage.isPresent()) {
            itinerary.setTravelPackage(travelPackage.get());
            return itineraryRepository.save(itinerary);
        }
        return null;
    }

    public void deleteItinerary(Long id) {
        itineraryRepository.deleteById(id);
    }

    public Itinerary addActivityToItinerary(Long itineraryId, Long activityId) {
        Optional<Itinerary> optionalItinerary = itineraryRepository.findById(itineraryId);
        Optional<Activity> optionalActivity = activityRepository.findById(activityId);
        if (optionalItinerary.isPresent() && optionalActivity.isPresent()) {
            Itinerary itinerary = optionalItinerary.get();
            Activity activity = optionalActivity.get();
            itinerary.getActivities().add(activity);
            activity.setItinerary(itinerary);
            return itineraryRepository.save(itinerary);
        }
        return null;
    }

    public Itinerary removeActivityFromItinerary(Long itineraryId, Long activityId) {
        Optional<Itinerary> optionalItinerary = itineraryRepository.findById(itineraryId);
        Optional<Activity> optionalActivity = activityRepository.findById(activityId);
        if (optionalItinerary.isPresent() && optionalActivity.isPresent()) {
            Itinerary itinerary = optionalItinerary.get();
            Activity activity = optionalActivity.get();
            itinerary.getActivities().remove(activity);
            activity.setItinerary(null);
            return itineraryRepository.save(itinerary);
        }
        return null;
    }
}