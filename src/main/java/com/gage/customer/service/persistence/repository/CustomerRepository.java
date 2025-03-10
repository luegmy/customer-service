package com.gage.customer.service.persistence.repository;

import com.gage.customer.service.persistence.entity.CustomerEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {

    List<CustomerEntity> findByRegionId(Long regionId);
    Optional<CustomerEntity> findByNumberId(String numberId);
}
