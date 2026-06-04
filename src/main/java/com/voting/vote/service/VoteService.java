package com.voting.vote.service;

import com.voting.vote.model.Brand;
import com.voting.vote.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class VoteService {

    private final BrandRepository brandRepository;

    public VoteService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    public List<Brand> getBrandsByVoteCountDesc() {
        return brandRepository.findAllByOrderByVoteCountDesc();
    }

    public Optional<Brand> getBrandById(Long id) {
        return brandRepository.findById(id);
    }

    @Transactional
    public Brand vote(Long brandId) {
        Brand brand = brandRepository.findByIdWithLock(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + brandId));
        brand.setVoteCount(brand.getVoteCount() + 1);
        return brandRepository.save(brand);
    }

    public Brand addBrand(String name) {
        if (brandRepository.findAll().stream().anyMatch(b -> b.getName().equalsIgnoreCase(name))) {
            throw new RuntimeException("Brand already exists: " + name);
        }
        return brandRepository.save(new Brand(name));
    }

    public long getTotalVotes() {
        return brandRepository.findAll().stream().mapToLong(Brand::getVoteCount).sum();
    }
}
