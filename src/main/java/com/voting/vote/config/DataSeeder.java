package com.voting.vote.config;

import com.voting.vote.model.Brand;
import com.voting.vote.repository.BrandRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final BrandRepository brandRepository;

    public DataSeeder(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    public void run(String... args) {
        if (brandRepository.count() == 0) {
            brandRepository.save(new Brand("Apple (iPhone)"));
            brandRepository.save(new Brand("Samsung Galaxy"));
            brandRepository.save(new Brand("Google Pixel"));
            brandRepository.save(new Brand("OnePlus"));
            brandRepository.save(new Brand("Xiaomi"));
            brandRepository.save(new Brand("Huawei"));
            brandRepository.save(new Brand("Oppo"));
            brandRepository.save(new Brand("Vivo"));
            System.out.println("✅ Seeded 8 mobile phone brands for voting.");
        }
    }
}