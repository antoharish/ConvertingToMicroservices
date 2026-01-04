package com.cts.project.review.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "package-service")
public interface PackageServiceClient {

    @GetMapping("/hotels/{id}")
    Object getHotelById(@PathVariable("id") Long id);
}

