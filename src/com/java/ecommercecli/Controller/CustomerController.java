package com.java.ecommercecli.Controller;

import com.java.ecommercecli.model.Customer;
import com.java.ecommercecli.Exception.CustomerExistsException;
import com.java.ecommercecli.Exception.CustomerNotFoundException;
import com.java.ecommercecli.Exception.InvalidCredentialsException;
import com.java.ecommercecli.Service.CustomerService;

public class CustomerController {

    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    public Customer save(Customer customer) throws CustomerExistsException {
        return customerService.save(customer);
    }

    public Customer login(String email, String password) throws CustomerNotFoundException, InvalidCredentialsException {
        return customerService.login(email, password);
    }
}