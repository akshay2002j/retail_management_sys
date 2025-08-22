package com.retiler_management_system.service;

import com.retiler_management_system.entity.Customer;
import com.retiler_management_system.entity.Product;
import com.retiler_management_system.entity.Retailer;
import com.retiler_management_system.exception.ProductNotFound;
import com.retiler_management_system.exception.UserNotFoundException;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class RetailerService {

    Set<Retailer> retailers = new HashSet<>();

    public RetailerService() {
        retailers = new HashSet<Retailer>();
    }

    public Set<Retailer> getRetailers() {
        return retailers;
    }

    public void setRetailers(Retailer retailers) {
        this.retailers.add(retailers);
    }

    public Retailer getRetailerById(int id) {

//        for (Retailer retailer : retailers) {
//            if (retailer.getRetailerId() == id) {
//                return retailer;
//            }
//        }
//        return null;
        return retailers.
                stream().
                filter(retailer -> retailer.getRetailerId() == id).
                findFirst().orElse(null);
    }

    public void addProduct(Product product, int customerId, int retailerId) {
//        for (Retailer retailer :retailers){
//            if (retailer.getRetailerId() == retailerId){
//                boolean isCustomer = false;
//                for (Customer customer : retailer.getCustomerList()){
//                    if (customer.getCustomerId() == customerId){
//                        isCustomer=true;
//                        customer.getProductList().add(product);
//                        retailer.getCustomerList().add(customer);
//                        break;
//                    }
//                }
//                if (!isCustomer){
//                    throw  new UserNotFoundException("Customer not found with id " + customerId);
//                }
//
//                break;
//            }
//        }

        retailers.
                stream().
                filter(retailer -> retailer.getRetailerId() == retailerId).findFirst().ifPresent(
                        retailer -> {
                            retailer.getProductsList().add(product);
                            retailer.getCustomerList().stream().
                                    filter(customer -> customer.getCustomerId() == customerId).
                                    findFirst().ifPresent(customer -> customer.getProductList().add(product));
                        });

    }

    public void addCustomer(Customer customer, int retailerId) {
//        for (Retailer retailer : retailers) {
//            if (retailer.getRetailerId() == retailerId) {
//                retailer.getCustomerList().add(customer);
//                break;
//            }
//        }
        retailers.stream().filter(retailer -> retailer.getRetailerId() == retailerId).findFirst().ifPresent(retailer -> {
            retailer.getCustomerList().add(customer);
        });
    }

    public void updateProduct(int productId, BigDecimal productPrice, int productQuantity, int retailerId, int customerId) {

//        for (Retailer retailer : retailers) {
//            if (retailer.getRetailerId() == retailerId) {
//                boolean isProduct = false;
//                for (Customer customer : retailer.getCustomerList()) {
//                    if (customer.getCustomerId() == customerId) {
//                        // System.err.println("inside the desired customer");
//                        for (Product product : customer.getProductList()) {
//                            if (product.getProductId() == productId) {
//                                isProduct = true;
//                                System.err.println("control in update product");
//                                product.setProductPrice(productPrice);
//                                product.setProductQuantity(productQuantity);
//                                break;
//
//                            }
//                        }
//                    }
//                }
//
//                if (!isProduct) {
//                    throw new ProductNotFound("Product not found with Id " + productId);
//                }
//            }
//        }


        //retailerSet --> Retailer object -> list of Customers->each customer has List of Product-->product object

//        retailers.stream().filter(retailer -> retailer.getRetailerId() == retailerId).findFirst().ifPresent(
//                retailer -> {
//                    retailer.getCustomerList().
//                            stream().filter(customer -> customer.getCustomerId() == customerId).findFirst().ifPresent(
//                            customer -> {
//                                customer.getProductList().stream().filter(product -> product.getProductId() == productId).findFirst().ifPresent(
//                                                product -> {
//                                                    product.setProductPrice(productPrice);
//                                                    product.setProductQuantity(productQuantity);
//                                                }
//                                        );
//                            }
//                    );
//                }
//        );

        retailers.stream().filter(retailer -> retailer.getRetailerId() == retailerId).findFirst().flatMap(
                retailer -> retailer.getCustomerList().
                         stream().filter(customer -> customer.getCustomerId() == customerId).
                         findFirst())
                .flatMap(customer -> customer.getProductList().stream().
                         filter(product -> product.getProductId() == productId).findFirst()).
                         ifPresent(product -> {
            product.setProductPrice(productPrice);
            product.setProductQuantity(productQuantity);
            }
        );

    }

    public void deleteCustomer(int customerId, int retailerId) {

//        for (Retailer retailer : retailers) {
//            if (retailer.getRetailerId() == retailerId) {
//                boolean isCustomer = false;
//                for (Customer customer : retailer.getCustomerList()) {
//                    if (customer.getCustomerId() == customerId) {
//                        isCustomer = true;
//                        retailer.getCustomerList().remove(customer);
//                        break;
//                    }
//                }
//                if (!isCustomer) {
//                    throw new UserNotFoundException("Customer not found with Id " + customerId);
//                }
//
//            }
//        }
        retailers.stream().filter(retailer ->  retailer.getRetailerId() == retailerId).findFirst().get().getCustomerList()
                .removeIf(customer -> customer.getCustomerId() == customerId);
    }

    public void getAllCustomers(int retailerId) {
//        for (Retailer retailer : retailers) {
//            if (retailer.getRetailerId() == retailerId) {
//                for (Customer customer : retailer.getCustomerList()) {
//                    System.out.println(customer.getCustomerId() + " | " + customer.getCustomerName());
//                }
//                break;
//            }
//        }
        retailers.stream().filter(retailer -> retailer.getRetailerId() == retailerId)
                .findFirst().ifPresent(retailer -> {
                    retailer.getCustomerList().forEach(System.out::println);
                });
    }

    public void getCustomerDetails(int customerId, int retailerId) {
        for (Retailer retailer : retailers) {
            if (retailer.getRetailerId() == retailerId) {
                boolean isCustomer = false;
                for (Customer customer : retailer.getCustomerList()) {
                    if (customer.getCustomerId() == customerId) {
                        isCustomer = true;
                        System.out.println(customer.getCustomerName() + ": - ");
                        for (Product product : customer.getProductList()) {
                            System.out.println(product.getProductId() + " | " + product.getProductName() + " | " + product.getProductPrice() + " | " + product.getProductQuantity());
                        }
                        break;
                    }

                }
                if (!isCustomer) {
                    throw new UserNotFoundException("Customer not found with Id " + customerId);
                }
            }
        }
    }

    public void addRetailer(Retailer retailer) {
        retailers.add(retailer);
    }

    public void deleteProduct(int productId, int retailerId) {
        for (Retailer retailer : retailers) {
            if (retailer.getRetailerId() == retailerId) {
                boolean isProduct = false;
                for (Product product : retailer.getProductsList()) {
                    if (product.getProductId() == productId) {
                        isProduct = true;
                        retailer.getProductsList().remove(product);
                        break;
                    }
                }
                if (!isProduct) {
                    throw new ProductNotFound("Product not found with Id: " + productId);
                }
                break;
            }
        }
    }

    public boolean isCustomerExist(int customerId, int retailerId) {
        for (Retailer retailer : retailers) {
            if (retailer.getRetailerId() == retailerId) {
                for (Customer customer : retailer.getCustomerList()) {
                    if (customer.getCustomerId() == customerId) {
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    public boolean isCustomerRegistered(int customerId) {
//        for (Retailer retailer : retailers) {
//            for (Customer customer : retailer.getCustomerList()) {
//                if (customer.getCustomerId() == customerId) {
//                    return true;
//                }
//            }
//        }
//        return false;

        retailers.stream().filter(retailer -> {
               retailer.getCustomerList().stream().
                    filter(customer -> customer.getCustomerId() == customerId).findFirst().get();
            }
        );
    }

    public void getAllProducts(int retailerId) {
//        for (Retailer retailer : retailers) {
//            if (retailer.getRetailerId() == retailerId) {
//                for (Product product : retailer.getProductsList()) {
//                    System.out.println(product.getProductName() + " | " + product.getProductPrice());
//                }
//            }
//        }

        retailers.stream().filter(retailer -> retailer.getRetailerId() == retailerId).
                findFirst().ifPresent(retailer -> {
                     retailer.getProductsList().forEach(System.out::println);
        });
    }
}
