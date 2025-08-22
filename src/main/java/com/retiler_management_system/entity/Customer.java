package com.retiler_management_system.entity;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    Integer customerId;
    String customerName;
    String customerEmail;
    String password;
    String customerPhone;
    String zipCode;
    List<Product> productList = new ArrayList<>();

    public Customer(Integer customerId, String customerName, String customerEmail, String password, String customerPhone, String zipCode) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.password = password;
        this.customerPhone = customerPhone;
        this.zipCode = zipCode;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getPassword() {
        return password;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public List<Product> getProductList() {
        return productList;
    }
    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", password='" + password + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", zipCode='" + zipCode + '\'' +
                ", productList=" + productList +
                '}';
    }
}
