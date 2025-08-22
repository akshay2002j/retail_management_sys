package com.retiler_management_system;

import com.retiler_management_system.entity.Customer;
import com.retiler_management_system.entity.Order;
import com.retiler_management_system.entity.Product;
import com.retiler_management_system.entity.Retailer;
import com.retiler_management_system.exception.ProductNotFound;
import com.retiler_management_system.exception.UserNotFoundException;

import com.retiler_management_system.exception.WrongDataFormat;
import com.retiler_management_system.service.CustomerService;
import com.retiler_management_system.service.RetailerService;
import com.retiler_management_system.utility.RegularExp;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RetailerService retailerService = new RetailerService();
        CustomerService customerService = new CustomerService();

        while (true) {

            System.out.println("Who are you? Customer or Retailer?");
            String role = scanner.nextLine();

            switch (role) {

                case "Retailer" -> {
                    try {
                        System.out.println("\nWelcome Retailer");
                        System.out.print("Are you already registered? (1 = Yes, 0 = No): ");
                        int isRegistered = scanner.nextInt();

                        if (isRegistered == 1) {
                            System.out.print("Enter your Retailer ID: ");
                            int retailerId = scanner.nextInt();


                            if (retailerService.getRetailerById(retailerId) == null) {
                                System.out.println("Invalid Retailer ID");
                                continue;
                            }

                            System.out.println("--- Retailer Options ---");
                            System.out.println("1. Add Customer");
                            System.out.println("2. Add Product");
                            System.out.println("3. Update Product");
                            System.out.println("4. Delete Product");
                            System.out.println("5. Delete Customer");
                            System.out.println("6. Get Products by Customer ID");
                            System.out.println("7. Get All Customers of retailer");
                            System.out.println("8. Get Orders by Retailer ID");
                            System.out.println("9. Exit ");

                            System.out.print("Enter your choice: ");
                            int choice = scanner.nextInt();
                            scanner.nextLine();

                            switch (choice) {
                                case 1 -> {
                                    try {
                                        System.out.print("Customer ID: ");
                                        int userId = scanner.nextInt();
                                        scanner.nextLine();
                                        System.out.print("Name: ");
                                        String name = scanner.nextLine();
                                        System.out.print("Password: ");
                                        String password = scanner.nextLine();
                                        if(!RegularExp.validatePassword(password)){
                                            System.out.println("Invalid Password");
                                            continue;
                                        }
                                        System.out.print("Email: ");
                                        String email = scanner.nextLine();
                                        scanner.nextLine();
                                        if (!RegularExp.validateEmail(email)) {
                                            System.out.println("Invalid Email");
                                            continue;
                                        }
                                        System.out.print("Phone: ");
                                        String phone = scanner.nextLine();
                                        System.out.print("Zip code: ");
                                        String zip = scanner.nextLine();
                                        retailerService.addCustomer(new Customer(userId, name, password, email, phone, zip), retailerId);
                                        System.out.println("Customer added successfully.");
                                    } catch (InputMismatchException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                                case 2 -> {
                                    try {
                                        System.out.print("Customer ID: ");
                                        int customerId = scanner.nextInt();
                                        scanner.nextLine();
                                        if (!retailerService.isCustomerExist(customerId, retailerId)) {
                                            System.out.println("Customer does not exist");
                                            continue;
                                        }
                                        System.out.print("Product ID: ");
                                        int productId = scanner.nextInt();
                                        scanner.nextLine();
                                        System.out.print("Product Name: ");
                                        String productName = scanner.nextLine();
                                        System.out.print("Quantity: ");
                                        int quantity = scanner.nextInt();
                                        System.out.print("Price: ");
                                        BigDecimal price = scanner.nextBigDecimal();
                                        scanner.nextLine();
                                        System.out.print("Category: ");
                                        String category = scanner.nextLine();
                                        retailerService.addProduct(new Product(productId, productName, quantity, price, category), customerId, retailerId);
                                        System.out.println("Product added successfully.");
                                    } catch (InputMismatchException e) {
                                        System.out.println("Invalid input" + e.getMessage());
                                    } catch (UserNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                                case 3 -> {

                                    try {
                                        System.out.print("Product ID: ");
                                        int updateId = scanner.nextInt();
                                        System.out.print("New Price: ");
                                        BigDecimal newPrice = scanner.nextBigDecimal();
                                        System.out.print("New Quantity: ");
                                        int newQty = scanner.nextInt();
                                        System.out.println("Enter the Customer Id: ");
                                        int customerId = scanner.nextInt();
                                        scanner.nextLine();
                                        retailerService.updateProduct(updateId, newPrice, newQty, retailerId, customerId);
                                        System.out.println("Product updated successfully.");
                                    } catch (InputMismatchException e) {
                                        System.out.println("Invalid input " + e.getMessage());
                                    } catch (ProductNotFound productNotFound) {
                                        System.out.println(productNotFound.getMessage());
                                    }

                                }
                                case 4 -> {
                                    try {
                                        System.out.print("Product ID to delete: ");
                                        int deleteProductId = scanner.nextInt();
                                        retailerService.deleteProduct(deleteProductId, retailerId);
                                        System.out.println("Product deleted successfully.");
                                    } catch (InputMismatchException e) {
                                        System.out.println("Invalid input " + e.getMessage());
                                    } catch (ProductNotFound productNotFound) {
                                        System.out.println(productNotFound.getMessage());
                                    }
                                }
                                case 5 -> {
                                    try {
                                        System.out.print("Customer ID to delete: ");
                                        int deleteCustomerId = scanner.nextInt();
                                        retailerService.deleteCustomer(deleteCustomerId, retailerId);
                                        System.out.println("Customer deleted successfully.");
                                    } catch (InputMismatchException e) {
                                        System.out.println("Invalid input " + e.getMessage());
                                    } catch (UserNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }

                                }
                                case 6 -> {
                                    try {
                                        System.out.print("Customer ID to get details: ");
                                        int getCustomerId = scanner.nextInt();
                                        scanner.nextLine();
                                        retailerService.getCustomerDetails(getCustomerId, retailerId);
                                    } catch (InputMismatchException e) {
                                        System.out.println("Invalid input " + e.getMessage());
                                    } catch (UserNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                                case 7 -> {
                                    retailerService.getAllCustomers(retailerId);
                                    System.out.println("Customer retrieved successfully.");
                                }
                                case 8 ->{
                                   // System.out.print("Customer ID to get details: ");
                                   // int customerId = scanner.nextInt();
                                   // customerService.getOrders(customerId);
                                    customerService.getAllOrders();
                                }
                                case 9 -> {
                                    System.out.println("Exiting system. Goodbye!");
                                    scanner.close();
                                    System.exit(0);
                                }
                                default -> System.out.println("Invalid option. Please try again.");
                            }

                        } else if (isRegistered == 0) {
                            scanner.nextLine();
                            System.out.println("Registration:");
                            System.out.print("Retailer ID: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Name: ");
                            String name = scanner.nextLine();
                            System.out.print("Username: ");
                            String username = scanner.nextLine();
                            if (!RegularExp.validateUsername(username)) {
                                System.out.println("Invalid Username");
                                continue;
                            }
                            System.out.print("Password: ");
                            String password = scanner.nextLine();
                            if (!RegularExp.validatePassword(password)) {
                                System.out.println("Invalid Password");
                                continue;
                            }
                            System.out.print("Business Name: ");
                            String business = scanner.nextLine();

                            retailerService.addRetailer(new Retailer(id, name, username, password, business));
                            System.out.println("Retailer registered successfully.");
                        } else {
                            System.out.println("In2valid input. Please enter 1 or 0.");
                        }

                    } catch (InputMismatchException e) {
                        scanner.nextLine();
                        System.out.println("Invalid input format. Please enter the correct data type.");
                    } catch (WrongDataFormat e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("An unexpected error occurred: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                case "Customer" -> {
                    System.out.println("Welcome Customer");

                    System.out.print("Are you already registered? (1 = Yes, 0 = No): ");
                    int isRegistered = scanner.nextInt();
                    if (isRegistered == 0) {
                        System.out.print("Customer ID: ");
                        int userId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Password: ");
                        String password = scanner.nextLine();
                        if (!RegularExp.validatePassword(password)) {
                            System.out.println("Invalid Password");
                            continue;
                        }
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        if(!RegularExp.validateEmail(email)) {
                            System.out.println("Invalid Email");
                            continue;
                        }
                        System.out.print("Phone: ");
                        String phone = scanner.nextLine();
                        System.out.print("Zip code: ");
                        String zip = scanner.nextLine();
                        System.out.print("Enter Retailer Id: ");
                        int retailerId = scanner.nextInt();
                        scanner.nextLine();
                        retailerService.addCustomer(new Customer(userId, name, password, email, phone, zip), retailerId);
                        System.out.println("Customer added successfully.");                    }
                    else {
                        System.out.println("Please enter a Customer Id :");
                        int customerId = scanner.nextInt();
                            scanner.nextLine();
                        if(!retailerService.isCustomerRegistered(customerId)){
                            System.out.println("Customer not registered. Please try again.");
                            continue;
                        }
                        System.out.println("--- Customer Options ---");
                        System.out.println("1.  Get Product list");
                        System.out.println("2. Place order");
                        System.out.println("3. Exit");

                        System.out.print("Enter your choice: ");
                        int choice = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice) {
                            case 1 ->{
                                System.out.println("Please enter the Retailer ID :");
                                int retailerId = scanner.nextInt();
                                scanner.nextLine();
                                retailerService.getAllProducts(retailerId);
                            }
                            case 2 ->{
                                System.out.println("Please enter the Product IDs to place Orders :");
                                HashMap<Integer, Integer> products = new HashMap<>();
                                boolean hasCompleted = true;
                                do{
                                    int productId = scanner.nextInt();
                                    int  quantity = scanner.nextInt();
                                    products.put(productId, quantity);
                                    System.out.println("Want to Add more Products 1 for continue and 0 for not");
                                    int res = scanner.nextInt();
                                    if(res == 0){
                                        hasCompleted = false;
                                    }

                                }
                                while (hasCompleted);

                                scanner.nextLine();
                                customerService.placeOrder(new Order(customerId,products));
                            }
                        }
                    }
                }
            }
        }
    }
}
