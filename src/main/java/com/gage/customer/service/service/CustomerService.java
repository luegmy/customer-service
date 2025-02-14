package com.gage.customer.service.service;

import com.gage.customer.service.persistence.entity.CustomerEntity;
import com.gage.customer.service.persistence.entity.RegionEntity;

import java.util.List;

 public interface CustomerService {

     List<CustomerEntity> findCustomerAll();

     List<CustomerEntity> findCustomersByRegion(Long idRegion);

     CustomerEntity createCustomer(CustomerEntity customer);

     CustomerEntity updateCustomer(CustomerEntity customer);

     CustomerEntity deleteCustomer(CustomerEntity customer);

     CustomerEntity getCustomer(Long id);
 }
