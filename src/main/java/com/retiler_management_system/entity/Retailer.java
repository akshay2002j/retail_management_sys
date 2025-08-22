package com.retiler_management_system.entity;


import java.util.HashSet;
import java.util.Set;
 
public class Retailer {
    
    Integer retailerId;
    String name;
    String username;
    String password;
    String businessName;
    Set<Product> productsList = new HashSet<>();
    Set<Customer> customerList =  new HashSet<>();

   public Retailer (Integer retailerId, String name, String username, String password, String businessName) {
        this.retailerId = retailerId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.businessName = businessName;

    }

    public Integer getRetailerId() {
        return retailerId;
    }
    public void setRetailerId(Integer retailerId) {
        this.retailerId = retailerId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getBusinessName() {
        return businessName;
    }
    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }
    public Set<Product> getProductsList() {
        return productsList;
    }
    public void setProductsList(Set<Product> productsList) {
        this.productsList = productsList;
    }
    public Set<Customer> getCustomerList() {
        return customerList;
    }
    public void setCustomerList(Set<Customer> customerList) {
        this.customerList = customerList;
    }

    @Override
    public String toString() {
        return "Retailer{" +
                "retailerId=" + retailerId +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", businessName='" + businessName + '\'' +
                ", productsList=" + productsList +
                ", customerList=" + customerList +
                '}';
    }
}
