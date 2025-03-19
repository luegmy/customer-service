package com.gage.customer.service.service;

import com.gage.customer.service.CustomerAbstractTest;
import com.gage.customer.service.dto.CustomerDTO;
import com.gage.customer.service.exception.CustomerAlreadyExistsException;
import com.gage.customer.service.exception.NoFoundCustomerException;
import com.gage.customer.service.exception.NoFoundRegionException;
import com.gage.customer.service.mapper.CustomerMapper;
import com.gage.customer.service.persistence.entity.CustomerEntity;
import com.gage.customer.service.persistence.entity.RegionEntity;
import com.gage.customer.service.persistence.repository.CustomerRepository;
import com.gage.customer.service.persistence.repository.RegionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest extends CustomerAbstractTest {

    @Mock
    CustomerRepository customerRepository;

    @Mock
    RegionRepository regionRepository;

    @Mock
    CustomerMapper mapper;

    @InjectMocks
    CustomerServiceImpl customerService;

    private CustomerDTO customerDTO;
    private CustomerEntity customerEntity;

    @BeforeEach
    void setUp() throws Exception {
        customerDTO = convertToObject("customer.json", CustomerDTO.class);
        customerEntity = convertToObject("customer.json", CustomerEntity.class);
    }


    @Test
    void createCustomer_WhenCustomerDoesNotExist_ThenShouldSaveCustomer() {
        when(customerRepository.findByNumberId(anyString())).thenReturn(Optional.empty());
        when(mapper.toCustomerEntity(any(CustomerDTO.class))).thenReturn(customerEntity);
        when(regionRepository.findByName(anyString())).thenReturn(Optional.of(new RegionEntity("Latinoamérica")));
        when(customerRepository.save(any(CustomerEntity.class))).thenReturn(customerEntity);

        customerService.createCustomer(customerDTO);

        verify(customerRepository, times(1)).findByNumberId(anyString());
        verify(mapper, times(1)).toCustomerEntity(any(CustomerDTO.class));
        verify(customerRepository, times(1)).save(any(CustomerEntity.class));
    }

    @Test
    void createCustomer_WhenCustomerAlreadyExists_ThenShouldThrowException() {

        doReturn(Optional.of(customerEntity)).when(customerRepository).findByNumberId(anyString());

        CustomerAlreadyExistsException exception = assertThrows(CustomerAlreadyExistsException.class,
                () -> customerService.createCustomer(customerDTO));

        assertEquals(HttpStatus.CONFLICT, exception.getStatus());
        verify(customerRepository, never()).save(any(CustomerEntity.class));
    }

    @Test
    void findCustomerByRegionId_WhenRegionNoExists_ThenShouldReturnException() {

        NoFoundRegionException exception = assertThrows(NoFoundRegionException.class, () ->
                customerService.createCustomer(customerDTO));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
        verify(customerRepository, never()).save(any(CustomerEntity.class));
    }

    @Test
    void findCustomerAll_WhenCustomerExists_ThenShouldReturnListCustomer() {
        when(customerRepository.findAll()).thenReturn(List.of(customerEntity));
        when(mapper.toCustomerDTO(any(CustomerEntity.class))).thenReturn(customerDTO);

        List<CustomerDTO> list = customerService.findCustomerAll();

        assertNotNull(list);
        assertEquals(1, list.size());
        verify(customerRepository, times(1)).findAll();
        verify(mapper, times(1)).toCustomerDTO(any(CustomerEntity.class));
    }

    @Test
    void getCustomerById_WhenCustomerExists_ThenShouldReturnCustomer() {
        Long idCustomer = 1L;

        when(customerRepository.findById(idCustomer)).thenReturn(Optional.of(customerEntity));
        when(mapper.toCustomerDTO(any(CustomerEntity.class))).thenReturn(customerDTO);

        CustomerDTO customer = customerService.getCustomer(idCustomer);

        assertNotNull(customer);
        verify(customerRepository, times(1)).findById(idCustomer);
        verify(mapper, times(1)).toCustomerDTO(any(CustomerEntity.class));
    }

    @Test
    void findCustomerByRegionId_WhenCustomerExists_ThenShouldReturnCustomer() {
        Long idRegion = 1L;

        when(customerRepository.findByRegionId(idRegion)).thenReturn(List.of(customerEntity));
        when(mapper.toCustomerDTO(any(CustomerEntity.class))).thenReturn(customerDTO);

        List<CustomerDTO> list = customerService.findCustomersByRegion(idRegion);

        assertNotNull(list);
        assertEquals(1, list.size());
        verify(customerRepository, times(1)).findByRegionId(idRegion);
        verify(mapper, times(1)).toCustomerDTO(any(CustomerEntity.class));
    }



    @Test
    void updateCustomer_WhenCustomerExists_ThenShouldUpdateCustomer() {
        when(customerRepository.findById(anyLong())).thenReturn(Optional.of(customerEntity));
        when(customerRepository.save(any(CustomerEntity.class))).thenReturn(customerEntity);
        when(mapper.toCustomerDTO(customerEntity)).thenReturn(customerDTO);

        CustomerDTO result = customerService.updateCustomer(customerDTO, 1L);

        assertNotNull(result);
        assertEquals("10160813", result.getNumberId());
        verify(customerRepository, times(1)).findById(anyLong());
        verify(customerRepository, times(1)).save(any(CustomerEntity.class));
    }

    @Test
    void updateCustomer_WhenNoFoundCustomer_ThenShouldThrowException() {
        when(customerRepository.findById(anyLong())).thenReturn(Optional.empty());

        NoFoundCustomerException exception = assertThrows(NoFoundCustomerException.class,
                () -> customerService.updateCustomer(customerDTO, 1L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
        verify(customerRepository, never()).save(any(CustomerEntity.class));
    }


    @Test
    void deleteCustomer_WhenCustomerExists_ThenShouldDeleteCustomer() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customerEntity));
        doNothing().when(customerRepository).deleteById(1L);

        customerService.deleteCustomer(1L);

        verify(customerRepository, times(1)).findById(1L);
        verify(customerRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteCustomer_WhenCustomerNotFound_ThenShouldThrowException() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NoFoundCustomerException.class, () -> customerService.deleteCustomer(1L));

        verify(customerRepository, never()).deleteById(1L);
    }
}
