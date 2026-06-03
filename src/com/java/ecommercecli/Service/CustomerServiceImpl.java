package com.java.ecommercecli.Service;

import com.java.ecommercecli.Service.CustomerService;
import com.java.ecommercecli.model.Customer;
import com.java.ecommercecli.Exception.CustomerExistsException;
import com.java.ecommercecli.Exception.CustomerNotFoundException;
import com.java.ecommercecli.Exception.InvalidCredentialsException;
import com.java.ecommercecli.Repository.CustomerRepository;

public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer save(Customer customer) throws CustomerExistsException {
        // Check if customer already exists
        Customer existingCustomer = customerRepository.existsByEmail(customer.getEmail());

        if (existingCustomer != null) {
            throw new CustomerExistsException("Customer already exists with email: " + customer.getEmail());
        }

        // Save new customer
        customerRepository.save(customer);
        return customer;
    }

    @Override
    public Customer login(String email, String password) throws CustomerNotFoundException, InvalidCredentialsException {
        // Find customer by email
        Customer existingCustomer = customerRepository.existsByEmail(email);

        if (existingCustomer == null) {
            throw new CustomerNotFoundException("Customer not found with email: " + email);
        }

        // Check password
        if (existingCustomer.getPassword() != null && existingCustomer.getPassword().equals(password)) {
            return existingCustomer;
        } else {
            throw new InvalidCredentialsException("Invalid password");
        }
    }
}