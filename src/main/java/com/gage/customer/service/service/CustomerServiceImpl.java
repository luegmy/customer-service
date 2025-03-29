package com.gage.customer.service.service;

import com.gage.customer.service.dto.CustomerDTO;
import com.gage.customer.service.exception.CustomerAlreadyExistsException;
import com.gage.customer.service.exception.NoFoundCustomerException;
import com.gage.customer.service.exception.NoFoundRegionException;
import com.gage.customer.service.mapper.CustomerMapper;
import com.gage.customer.service.persistence.entity.CustomerEntity;
import com.gage.customer.service.persistence.entity.RegionEntity;
import com.gage.customer.service.persistence.repository.CustomerRepository;
import com.gage.customer.service.persistence.repository.RegionRepository;
import com.gage.customer.service.util.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final RegionRepository regionRepository;
    private final CustomerMapper mapper;

    @Override
    public List<CustomerDTO> findCustomerAll() {
        return customerRepository.findAll().stream()
                .map(mapper::toCustomerDTO)
                .toList();
    }

    @Override
    public List<CustomerDTO> findCustomersByRegion(Long idRegion) {
        return customerRepository.findByRegionId(idRegion).stream()
                .map(mapper::toCustomerDTO)
                .toList();
    }

    @Override
    public void createCustomer(CustomerDTO customer) {
        this.getCustomerByNumberId(customer.getNumberId());
        CustomerEntity customerEntity = mapper.toCustomerEntity(customer);
        customerEntity.setRegion(this.getRegionEntity(customer.getRegion().getName()));
        customerRepository.save(customerEntity);
    }

    @Override
    public CustomerDTO updateCustomer(CustomerDTO customer, Long id) {
        CustomerEntity customerEntity = this.getCustomerById(id);
        mapper.updateEntityFromDto(customer, customerEntity);
        return mapper.toCustomerDTO(customerRepository.save(customerEntity));
    }

    @Override
    public void deleteCustomer(Long id) {
        this.getCustomerById(id);
        customerRepository.deleteById(id);
    }

    @Override
    public CustomerDTO getCustomer(Long id) {
        return mapper.toCustomerDTO(this.getCustomerById(id));
    }

    private CustomerEntity getCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(() ->
                new NoFoundCustomerException(ErrorCode.CUSTOMER_NOT_FOUND, HttpStatus.NOT_FOUND));
    }

    private void getCustomerByNumberId(String numberId) {
        customerRepository.findByNumberId(numberId).ifPresent(customerEntity -> {
            throw new CustomerAlreadyExistsException(ErrorCode.CUSTOMER_ALREADY_EXISTS, HttpStatus.CONFLICT);
        });

    }

    private RegionEntity getRegionEntity(String name) {
        return regionRepository.findByName(name).orElseThrow(() ->
                new NoFoundRegionException(ErrorCode.REGION_NOT_FOUND,HttpStatus.NOT_FOUND));
    }
}
