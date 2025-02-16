package com.gage.customer.service.util;

import com.gage.customer.service.persistence.entity.CustomerEntity;
import com.gage.customer.service.persistence.entity.RegionEntity;
import com.gage.customer.service.persistence.repository.CustomerRepository;
import com.gage.customer.service.persistence.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final RegionRepository regionRepository;

    @Override
    public void run(String... args) throws Exception {
        if (this.regionRepository.count() == 0) {
            this.regionRepository.saveAll(List.of(
                    new RegionEntity("Norteamérica"),
                    new RegionEntity("Latinoamérica"),
                    new RegionEntity("Europa"),
                    new RegionEntity("Asia"),
                    new RegionEntity("África"),
                    new RegionEntity("Oceanía")
            ));
        }

        if (this.customerRepository.count() == 0) {
            this.customerRepository.saveAll(
                    List.of(
                            new CustomerEntity("10203040", "Juan", "Pérez", "juan.perez@example.com", "https://example.com/photos/juan.jpg",
                                    this.regionRepository.findByName("Latinoamérica").orElse(null), "Perú"),
                            new CustomerEntity("10203041", "María", "Gómez", "maria.gomez@example.com", "https://example.com/photos/maria.jpg",
                                    this.regionRepository.findByName("Europa").orElse(null), "España"),
                            new CustomerEntity("10203042", "Carlos", "Ramírez", "carlos.ramirez@example.com", "https://example.com/photos/carlos.jpg",
                                    this.regionRepository.findByName("Norteamérica").orElse(null), "México"),
                            new CustomerEntity("10203043", "Ana", "Fernández", "ana.fernandez@example.com", "https://example.com/photos/ana.jpg",
                                    this.regionRepository.findByName("Asia").orElse(null), "Japón"),
                            new CustomerEntity("10203044", "Pedro", "Sánchez", "pedro.sanchez@example.com", "https://example.com/photos/pedro.jpg",
                                    this.regionRepository.findByName("Oceanía").orElse(null), "Australia")
                    ));
        }
    }
}
