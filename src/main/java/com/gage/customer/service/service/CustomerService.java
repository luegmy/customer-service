package com.gage.customer.service.service;

import com.gage.customer.service.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {

    List<CustomerDTO> findCustomerAll();

    List<CustomerDTO> findCustomersByRegion(Long idRegion);

    void createCustomer(CustomerDTO customer);

    CustomerDTO updateCustomer(CustomerDTO customer, Long id);

    void deleteCustomer(Long id);

    CustomerDTO getCustomer(Long id);
}
