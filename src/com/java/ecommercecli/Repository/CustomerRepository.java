package com.java.ecommercecli.Repository;

import com.java.ecommercecli.model.Customer;
import com.java.ecommercecli.util.CsvReader;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {
    private CsvReader csvReader;
    private List<Customer> customers;

    public CustomerRepository(CsvReader csvReader) {
        this.csvReader = csvReader;
        this.customers = new ArrayList<>();
        loadCustomers();
    }

    private void loadCustomers() {
        List<Customer> loadedCustomers = csvReader.getCustomersFromCsv();
        if (loadedCustomers != null) {
            this.customers = loadedCustomers;
        }
    }

    // This returns Customer object (not Boolean)
    public Customer existsByEmail(String email) {
        if (customers == null || email == null) {
            return null;
        }

        for (Customer customer : customers) {
            if (customer.getEmail() != null && customer.getEmail().equalsIgnoreCase(email.trim())) {
                return customer; // Return the customer if found
            }
        }
        return null; // Return null if not found
    }

    public void save(Customer customer) {
        if (customer != null) {
            customers.add(customer);
            csvReader.saveCustomerToCsv(customer);
        }
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public void refreshData() {
        loadCustomers();
    }
}