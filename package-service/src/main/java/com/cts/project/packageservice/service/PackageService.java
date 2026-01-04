package com.cts.project.packageservice.service;

import com.cts.project.packageservice.model.TravelPackage;
import com.cts.project.packageservice.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PackageService {

    @Autowired
    private PackageRepository packageRepository;

    public List<TravelPackage> getAllPackages() {
        return packageRepository.findAll();
    }

    public Optional<TravelPackage> getPackageById(Long id) {
        return packageRepository.findById(id);
    }

    public List<TravelPackage> getPackagesByName(String name) {
        return packageRepository.findByName(name);
    }

    public TravelPackage createPackage(TravelPackage travelPackage) {
        return packageRepository.save(travelPackage);
    }

    public TravelPackage updatePackage(Long id, TravelPackage travelPackageDetails) {
        Optional<TravelPackage> optionalPackage = packageRepository.findById(id);
        if (optionalPackage.isPresent()) {
            TravelPackage existingPackage = optionalPackage.get();
            existingPackage.setName(travelPackageDetails.getName());
            existingPackage.setDescription(travelPackageDetails.getDescription());
            return packageRepository.save(existingPackage);
        }
        return null;
    }

    public void deletePackage(Long id) {
        packageRepository.deleteById(id);
    }
}