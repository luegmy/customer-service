package com.gage.customer.service.controller;

import com.gage.customer.service.dto.CustomerDTO;
import com.gage.customer.service.service.CustomerService;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "API para gestionar clientes")
@SuppressFBWarnings
public class CustomerController {

    private final CustomerService customerService;

    @PreAuthorize("hasAnyAuthority('SCOPE_read', 'SCOPE_write')")
    @Operation(summary = "Listar todos los clientes opcionalmente puede filtrar por region")
    @GetMapping
    public ResponseEntity<List<CustomerDTO>> listAllCustomers(
            @RequestParam(name = "regionId", required = false) Long regionId) {
        List<CustomerDTO> customers = (regionId == null) ?
                new ArrayList<>(customerService.findCustomerAll()) :
                new ArrayList<>(customerService.findCustomersByRegion(regionId));

        return ResponseEntity.ok(customers);
    }

    @Operation(summary = "Obtener un cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @PreAuthorize("hasAnyAuthority('SCOPE_read', 'SCOPE_write')")
    @GetMapping(value = "/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable("id") long id) {

        return ResponseEntity.ok(customerService.getCustomer(id));
    }

    @PreAuthorize("hasAnyAuthority('SCOPE_read', 'SCOPE_write')")
    @Operation(summary = "Crear un nuevo cliente")
    @ApiResponse(responseCode = "201", description = "Cliente creado exitosamente")
    @PostMapping
    public ResponseEntity<Void> createCustomer(@Valid @RequestBody CustomerDTO customer) {

        customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @PreAuthorize("hasAnyAuthority('SCOPE_read', 'SCOPE_write')")
    @Operation(summary = "Actualizar un cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @PutMapping(value = "/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(@PathVariable("id") long id, @RequestBody CustomerDTO customer) {

        return ResponseEntity.ok(customerService.updateCustomer(customer, id));
    }

    @PreAuthorize("hasAnyAuthority('SCOPE_read', 'SCOPE_write')")
    @Operation(summary = "Eliminar un cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("id") long id) {

        customerService.deleteCustomer(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
