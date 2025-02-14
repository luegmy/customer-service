package com.gage.customer.service.persistence.repository;

import com.gage.customer.service.persistence.entity.CustomerEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {

    List<CustomerEntity> findByRegionId(Long regionId);
    CustomerEntity findByNumberID(String numberID);
}
