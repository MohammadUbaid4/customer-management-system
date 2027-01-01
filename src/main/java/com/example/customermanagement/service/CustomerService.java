
package com.example.customermanagement.service;

import com.example.customermanagement.entity.Customer;
import com.example.customermanagement.exception.CustomerNotFoundException;
import com.example.customermanagement.repository.CustomerRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final EmailService emailService;
    private final JdbcTemplate jdbcTemplate;

    public CustomerService(
            CustomerRepository customerRepository,
            EmailService emailService,
            JdbcTemplate jdbcTemplate) {

        this.customerRepository = customerRepository;
        this.emailService = emailService;
        this.jdbcTemplate = jdbcTemplate;
    }

    // Add customer
    public Customer saveCustomer(Customer customer) {

        Customer savedCustomer = customerRepository.save(customer);

        // Trigger welcome email asynchronously
        emailService.sendWelcomeEmail(
                savedCustomer.getEmail(),
                savedCustomer.getName()
        );

        return savedCustomer;
    }

    // Batch insert customers using JDBC
    @Transactional
    @CacheEvict(value = "customers", allEntries = true)
    public int batchInsertCustomers(List<Customer> customers) {

        String sql = """
                INSERT INTO customers (name, email, created_at)
                VALUES (?, ?, ?)
                """;

        LocalDateTime now = LocalDateTime.now();

        List<Object[]> batchArgs = customers.stream()
                .map(customer -> new Object[]{
                        customer.getName(),
                        customer.getEmail(),
                        Timestamp.valueOf(now)
                })
                .toList();

        int[] results = jdbcTemplate.batchUpdate(sql, batchArgs);

        // Trigger welcome emails asynchronously
        for (Customer customer : customers) {
            emailService.sendWelcomeEmail(
                    customer.getEmail(),
                    customer.getName()
            );
        }

        return results.length;
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get recent customers (last 7 days)
    public List<Customer> getRecentCustomers() {
        return customerRepository.findRecentCustomers();
    }

    // Get customer by ID with caching
    @Cacheable(value = "customers", key = "#id")
    public Customer getCustomerById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        )
                );
    }

    // Update customer and clear cache
    @CacheEvict(value = "customers", allEntries = true)
    public Customer updateCustomer(Long id, Customer customer) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        )
                );

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());

        return customerRepository.save(existingCustomer);
    }

    // Delete customer and clear cache
    @CacheEvict(value = "customers", allEntries = true)
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
