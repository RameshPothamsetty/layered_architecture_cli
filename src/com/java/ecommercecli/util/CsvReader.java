package com.java.ecommercecli.util;

import com.java.ecommercecli.model.Customer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public List<Customer> getCustomersFromCsv() {
        List<Customer> customers = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("customers-data.csv"));
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length >= 5) {
                    Customer customer = new Customer();
                    customer.setId(Integer.parseInt(data[0].trim()));
                    customer.setName(data[1].trim());
                    customer.setEmail(data[2].trim());
                    customer.setPassword(data[3].trim());
                    customer.setPhone(data[4].trim());
                    customers.add(customer);
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }
        return customers;
    }

    public void saveCustomerToCsv(Customer customer) {
        try {
            java.io.FileWriter fw = new java.io.FileWriter("customers-data.csv", true);
            java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);
            java.io.PrintWriter out = new java.io.PrintWriter(bw);

            java.io.File file = new java.io.File("customers-data.csv");
            if (file.length() == 0) {
                out.println("id,name,email,password,phone");
            }

            out.println(customer.getId() + "," +
                    customer.getName() + "," +
                    customer.getEmail() + "," +
                    customer.getPassword() + "," +
                    customer.getPhone());

            out.close();
            bw.close();
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
}