package com.cts.project.booking.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "package-service")
public interface PackageServiceClient {

    @GetMapping("/packages/{id}/ta")
    Object getPackageById(@PathVariable("id") Long id);

    @GetMapping("/flights/{id}")
    Object getFlightById(@PathVariable("id") Long id);

    @GetMapping("/hotels/{id}")
    Object getHotelById(@PathVariable("id") Long id);

    @GetMapping("/itineraries/{id}")
    Object getItineraryById(@PathVariable("id") Long id);
}

