package com.gage.customer.service.persistence.repository;

import com.gage.customer.service.persistence.entity.RegionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegionRepository extends JpaRepository<RegionEntity,Long> {

    Optional<RegionEntity> findByName(String name);

}
