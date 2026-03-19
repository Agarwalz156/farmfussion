package com.FarmFusion.FarmFusion.Service;

import com.FarmFusion.FarmFusion.entity.Products;
import com.FarmFusion.FarmFusion.exception.ResourceNotFoundException;
import com.FarmFusion.FarmFusion.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Productservice {

    private final ProductRepository repo;

    public Productservice(ProductRepository repo) {
        this.repo = repo;
    }

    public Products create(Products p) {
        p.setId(null); // ensure insert
        return repo.save(p);
    }

    public List<Products> getAll() {
        return repo.findAll();
    }

    public org.springframework.data.domain.Page<Products> getAllPaged(int page, int size) {
        return repo.findAll(org.springframework.data.domain.PageRequest.of(page, size));
    }

    public double getAveragePrice(String cropName) {
        List<Products> all = repo.findAll();
        return all.stream()
                .filter(p -> cropName == null || cropName.isBlank() || p.getName().toLowerCase().contains(cropName.toLowerCase()))
                .mapToDouble(p -> p.getPrice() != null ? p.getPrice() : 0)
                .average().orElse(0.0);
    }

    public String getPriceRecommendation(String cropName) {
        double avg = getAveragePrice(cropName);
        if (avg <= 0) return "No pricing data available yet.";
        if (avg < 2.0) return "Market is low; consider storing or waiting for higher demand.";
        if (avg < 5.0) return "Moderate price; good time to sell standard volumes.";
        return "High price; recommend selling now with profit margin.";
    }

    public Products getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
    }

    public Products update(Long id, Products updated) {
        Products existing = getById(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        return repo.save(existing);
    }

    public void delete(Long id) {
        Products existing = getById(id);
        repo.delete(existing);
    }

}
