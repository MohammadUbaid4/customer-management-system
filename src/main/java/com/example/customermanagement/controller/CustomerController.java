
package com.example.customermanagement.controller;

import com.example.customermanagement.entity.Customer;
import com.example.customermanagement.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@Tag(
        name = "Customer Management",
        description = "APIs for managing customer records"
)
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Add customer
    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(
            summary = "Add a new customer",
            description = "Creates and saves a new customer record"
    )
    public Customer addCustomer(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Customer details",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Customer.class)
                    )
            )
            @Valid @RequestBody Customer customer) {

        return customerService.saveCustomer(customer);
    }

    // Get all customers
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(
            summary = "Get all customers",
            description = "Retrieves the complete list of customers"
    )
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Get recent customers
    @GetMapping("/recent")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(
            summary = "Get recent customers",
            description = "Retrieves customers created within the last 7 days"
    )
    public List<Customer> getRecentCustomers() {
        return customerService.getRecentCustomers();
    }

    // Get customer by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(
            summary = "Get customer by ID",
            description = "Retrieves a customer using their unique ID"
    )
    public Customer getCustomerById(
            @Parameter(
                    description = "Unique ID of the customer",
                    example = "1",
                    required = true
            )
            @PathVariable("id") Long id) {

        return customerService.getCustomerById(id);
    }

    // Update customer
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(
            summary = "Update customer",
            description = "Updates an existing customer's name and email"
    )
    public Customer updateCustomer(
            @Parameter(
                    description = "ID of the customer to update",
                    example = "1",
                    required = true
            )
            @PathVariable("id") Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated customer details",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Customer.class)
                    )
            )
            @Valid @RequestBody Customer customer) {

        return customerService.updateCustomer(id, customer);
    }

    // Delete customer - ADMIN only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Delete customer",
            description = "Deletes a customer. ADMIN role is required."
    )
    public String deleteCustomer(
            @Parameter(
                    description = "ID of the customer to delete",
                    example = "1",
                    required = true
            )
            @PathVariable("id") Long id) {

        customerService.deleteCustomer(id);
        return "Customer deleted successfully";
    }
}
