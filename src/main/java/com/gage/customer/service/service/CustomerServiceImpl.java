package com.gage.customer.service.service;

import com.gage.customer.service.persistence.entity.CustomerEntity;
import com.gage.customer.service.persistence.entity.RegionEntity;
import com.gage.customer.service.persistence.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    @Override
    public List<CustomerEntity> findCustomerAll() {
        return customerRepository.findAll();
    }

    @Override
    public List<CustomerEntity> findCustomersByRegion(Long idRegion) {
        return customerRepository.findByRegionId(idRegion);
    }

    @Override
    public CustomerEntity createCustomer(CustomerEntity customer) {

        var numberId=customer.getNumberID();
        CustomerEntity customerDB = customerRepository.findByNumberID ( numberId);
        if (customerDB != null){
            return  customerDB;
        }

        customer.setState("CREATED");
        customerDB = customerRepository.save ( customer );
        return customerDB;
    }

    @Override
    public CustomerEntity updateCustomer(CustomerEntity customer) {
        CustomerEntity customerDB = getCustomer(customer.getId());
        if (customerDB == null){
            return  null;
        }
        customerDB.setFirstName(customer.getFirstName());
        customerDB.setLastName(customer.getLastName());
        customerDB.setEmail(customer.getEmail());
        customerDB.setPhotoUrl(customer.getPhotoUrl());

        return  customerRepository.save(customerDB);
    }

    @Override
    public CustomerEntity deleteCustomer(CustomerEntity customer) {
        CustomerEntity customerDB = getCustomer(customer.getId());
        if (customerDB ==null){
            return  null;
        }
        customer.setState("DELETED");
        return customerRepository.save(customer);
    }

    @Override
    public CustomerEntity getCustomer(Long id) {
        return  customerRepository.findById(id).orElse(null);
    }
}
