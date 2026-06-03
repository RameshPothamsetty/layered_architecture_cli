package com.java.ecommercecli.Ui;



import com.java.ecommercecli.Controller.CustomerController;
import com.java.ecommercecli.model.Customer;
import com.java.ecommercecli.Exception.CustomerExistsException;
import com.java.ecommercecli.Exception.InvalidCredentialsException;
import com.java.ecommercecli.Exception.CustomerNotFoundException;

import java.util.Scanner;

public class CustomerUi {
    private final CustomerController customerController;
    private final Scanner scanner;

    public CustomerUi(CustomerController customerController) {
        this.customerController = customerController;
        this.scanner = new Scanner(System.in);
    }

    public void showRegistrationForm() {
        System.out.println("\n=== Customer Registration ===");

        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Password: ");
            String password = scanner.nextLine();

            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();

            Customer customer = new Customer();
            Customer registeredCustomer = customerController.save(customer);

            System.out.println("✅ Registration Successful! Welcome " + registeredCustomer.getName());

        } catch (CustomerExistsException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid ID format! Please enter a number.");
        } catch (Exception e) {
            System.out.println("❌ Registration failed: " + e.getMessage());
        }
    }

    public void showLoginForm() {
        System.out.println("\n=== Customer Login ===");

        try {
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Password: ");
            String password = scanner.nextLine();

            Customer customer = customerController.login(email, password);
            System.out.println("✅ Login Successful! Welcome " + customer.getName());

        } catch (CustomerNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (InvalidCredentialsException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    public void showMainMenu() {
        while (true) {
            System.out.println("\n=== E-Commerce Customer System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    showRegistrationForm();
                    break;
                case 2:
                    showLoginForm();
                    break;
                case 3:
                    System.out.println("Thank you! Goodbye!");
                    return;
                default:
                    System.out.println("❌ Invalid option! Please choose 1, 2, or 3.");
            }
        }
    }
}
