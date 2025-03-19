package com.gage.customer.service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gage.customer.service.CustomerAbstractTest;
import com.gage.customer.service.config.SecurityConfig;
import com.gage.customer.service.dto.CustomerDTO;
import com.gage.customer.service.service.CustomerService;
import com.gage.customer.service.util.JwtUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc
class CustomerControllerTest extends CustomerAbstractTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CustomerService customerService;

    @MockitoBean
    JwtUtils jwtUtils;

    private CustomerDTO customerDTO;

    @BeforeEach
    void setUp() throws Exception {
        customerDTO = convertToObject("customer.json", CustomerDTO.class);
    }

    @Test
    @WithMockUser(username = "testUser", roles = "ADMIN")
    void shouldListAllCustomers() throws Exception {

        when(customerService.findCustomerAll()).thenReturn(List.of(customerDTO));

        mockMvc.perform(get("/api/customers")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + generateTokenValid())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].numberId").value("10160813"))
                .andExpect(jsonPath("$[0].firstName").value("Juan"));
    }

    @Test
    @WithMockUser(username = "testUser", roles = "ADMIN")
    void shouldReturnCustomerById() throws Exception {

        when(customerService.getCustomer(1L)).thenReturn(customerDTO);

        mockMvc.perform(get("/api/customers/1")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + generateTokenValid())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numberId").value("10160813"))
                .andExpect(jsonPath("$.firstName").value("Juan"));
    }

    @Test
    @WithMockUser(username = "testUser", roles = "ADMIN")
    void shouldCreateCustomer() throws Exception {

        String jsonRequest = new ObjectMapper().writeValueAsString(customerDTO);

        mockMvc.perform(post("/api/customers")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + generateTokenValid())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(username = "testUser", roles = "ADMIN")
    void shouldUpdateCustomer() throws Exception {

        String jsonRequest = new ObjectMapper().writeValueAsString(customerDTO);

        when(customerService.updateCustomer(any(CustomerDTO.class), eq(1L)))
                .thenReturn(customerDTO);

        mockMvc.perform(put("/api/customers/1")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + generateTokenValid())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numberId").value("10160813"))
                .andExpect(jsonPath("$.firstName").value("Juan"));
    }

    @Test
    @WithMockUser(username = "testUser", roles = "ADMIN")
    void shouldDeleteCustomer() throws Exception {

        doNothing().when(customerService).deleteCustomer(1L);

        mockMvc.perform(delete("/api/customers/1")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + generateTokenValid()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(username = "testUser", roles = "GUEST")
    void NoShouldDeleteCustomerByAccessDenied() throws Exception {

        doNothing().when(customerService).deleteCustomer(1L);

        mockMvc.perform(delete("/api/customers/1")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + generateTokenValid()))
                .andExpect(status().isForbidden());
    }
}
