package com.java.ecommercecli.Service;

import com.java.ecommercecli.model.Customer;
import com.java.ecommercecli.Exception.CustomerExistsException;
import com.java.ecommercecli.Exception.CustomerNotFoundException;
import com.java.ecommercecli.Exception.InvalidCredentialsException;

public interface CustomerService {
    Customer save(Customer customer) throws CustomerExistsException;
    Customer login(String email, String password) throws CustomerNotFoundException, InvalidCredentialsException;
}