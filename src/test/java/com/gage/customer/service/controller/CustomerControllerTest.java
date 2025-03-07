package com.gage.customer.service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gage.customer.service.CustomerAbstractTest;
import com.gage.customer.service.dto.CustomerDTO;
import com.gage.customer.service.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest extends CustomerAbstractTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CustomerService customerService;

    private CustomerDTO customerDTO;

    @BeforeEach
    void setUp() throws Exception {
        customerDTO = convertToObject("customer.json", CustomerDTO.class);
    }

    @Test
    void shouldListAllCustomers() throws Exception {

        when(customerService.findCustomerAll()).thenReturn(List.of(customerDTO));

        mockMvc.perform(get("/customers")
                        .with(SecurityMockMvcRequestPostProcessors.jwt()
                                .jwt(jwt -> jwt.claim("scope", "read")))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].numberId").value("10160813"))
                .andExpect(jsonPath("$[0].firstName").value("Juan"));
    }

    @Test
    void shouldReturnCustomerById() throws Exception {

        when(customerService.getCustomer(1L)).thenReturn(customerDTO);

        mockMvc.perform(get("/customers/1")
                        .with(SecurityMockMvcRequestPostProcessors.jwt()
                                .jwt(jwt -> jwt.claim("scope", "read")))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numberId").value("10160813"))
                .andExpect(jsonPath("$.firstName").value("Juan"));
    }

    @Test
    void shouldCreateCustomer() throws Exception {

        String jsonRequest = new ObjectMapper().writeValueAsString(customerDTO);

        mockMvc.perform(post("/customers")
                        .with(SecurityMockMvcRequestPostProcessors.jwt()
                                .jwt(jwt -> jwt.claim("scope", "read")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isCreated());
    }

    @Test
    void shouldUpdateCustomer() throws Exception {

        String jsonRequest = new ObjectMapper().writeValueAsString(customerDTO);

        when(customerService.updateCustomer(any(CustomerDTO.class), eq(1L)))
                .thenReturn(customerDTO);

        mockMvc.perform(put("/customers/1")
                        .with(SecurityMockMvcRequestPostProcessors.jwt()
                                .jwt(jwt -> jwt.claim("scope", "read")))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numberId").value("10160813"))
                .andExpect(jsonPath("$.firstName").value("Juan"));
    }

    @Test
    void shouldDeleteCustomer() throws Exception {

        doNothing().when(customerService).deleteCustomer(1L);

        mockMvc.perform(delete("/customers/1")
                .with(SecurityMockMvcRequestPostProcessors.jwt()
                        .jwt(jwt -> jwt.claim("scope", "read"))))
                .andExpect(status().isNoContent());
    }

}
