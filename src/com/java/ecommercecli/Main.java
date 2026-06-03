package com.java.ecommercecli;

import com.java.ecommercecli.Controller.CustomerController;
import com.java.ecommercecli.Repository.CustomerRepository;
import com.java.ecommercecli.Service.CustomerService;
import com.java.ecommercecli.Service.CustomerServiceImpl;
import com.java.ecommercecli.Ui.CustomerUi;
import com.java.ecommercecli.util.CsvReader;




public class Main {
    public static void main(String[] args) {
        // Dependency Injection - Single instance creation
        CsvReader csvReader = new CsvReader();
        CustomerRepository customerRepository = new CustomerRepository(csvReader);
        CustomerService customerService = new CustomerServiceImpl(customerRepository);
        CustomerController customerController = new CustomerController(customerService);
        CustomerUi customerUi = new CustomerUi(customerController);

        // Start the application
        customerUi.showMainMenu();
    }
}