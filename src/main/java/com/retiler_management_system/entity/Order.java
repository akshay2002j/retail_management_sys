package com.retiler_management_system.entity;

import java.util.HashMap;
import java.util.Map;

public class Order {
    int customerId;
    Map<Integer, Integer> products = new HashMap<>();

    public Order(int customerId, Map<Integer, Integer> products) {
        this.customerId = customerId;
        this.products = products;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public Map<Integer, Integer> getProducts() {
        return products;
    }

    public void setProducts(Map<Integer, Integer> products) {
        this.products = products;
    }
}
