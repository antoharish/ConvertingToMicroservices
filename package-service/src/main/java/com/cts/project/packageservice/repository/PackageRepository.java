package com.cts.project.packageservice.repository;

import com.cts.project.packageservice.model.TravelPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PackageRepository extends JpaRepository<TravelPackage, Long> {
    List<TravelPackage> findByName(String name);
}