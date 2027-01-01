
package com.example.customermanagement.controller;

import com.example.customermanagement.entity.Customer;
import com.example.customermanagement.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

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
    @Operation(summary = "Add a new customer")
    public Customer addCustomer(
            @Valid @RequestBody Customer customer) {

        return customerService.saveCustomer(customer);
    }

    // Batch insert customers
    @PostMapping("/batch")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(
            summary = "Batch insert customers",
            description = "Inserts multiple customers using JDBC batch processing"
    )
    public String batchInsertCustomers(
            @Valid @RequestBody List<@Valid Customer> customers) {

        if (customers.isEmpty()) {
            throw new IllegalArgumentException(
                    "Customer list cannot be empty"
            );
        }

        int insertedCount =
                customerService.batchInsertCustomers(customers);

        return insertedCount + " customers inserted successfully";
    }

    // Get all customers
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get all customers")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Get recent customers
    @GetMapping("/recent")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get recent customers")
    public List<Customer> getRecentCustomers() {
        return customerService.getRecentCustomers();
    }

    // Get customer by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Get customer by ID")
    public Customer getCustomerById(
            @Parameter(description = "Unique customer ID")
            @PathVariable("id") Long id) {

        return customerService.getCustomerById(id);
    }

    // Update customer
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Update customer")
    public Customer updateCustomer(
            @PathVariable("id") Long id,
            @Valid @RequestBody Customer customer) {

        return customerService.updateCustomer(id, customer);
    }

    // Delete customer - ADMIN only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete customer")
    public String deleteCustomer(@PathVariable("id") Long id) {

        customerService.deleteCustomer(id);
        return "Customer deleted successfully";
    }
}
