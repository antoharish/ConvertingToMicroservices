package com.cts.project.packageservice.repository;

import com.cts.project.packageservice.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findByTravelPackageId(Long travelPackageId);
}