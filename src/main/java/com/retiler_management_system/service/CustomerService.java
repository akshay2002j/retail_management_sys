package com.retiler_management_system.service;

import com.retiler_management_system.entity.Order;

import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class CustomerService {

    Queue<Order> orders = new LinkedList<>();
    RetailerService retailerService;
    public CustomerService() {
        retailerService = new RetailerService();
    }

   public void placeOrder(Order order){
       orders.add(order);
   }

   public void getOrders(int customerId){
       for(Order order : orders){
           if(order.getCustomerId() == customerId){
               System.out.println("Order History for Customer with Customer Id :- " + order.getCustomerId());
               for (Map.Entry<Integer, Integer> entry : order.getProducts().entrySet()) {
                   int productId = entry.getKey();
                   int productQuantity = entry.getValue();

                   System.out.println( "Product Id :- "+ productId + " " +"Product Quantity:- " +productQuantity);

               }
           }
       }
   }

   public void getAllOrders(){
       for(Order order : orders){

           System.out.println("Order History for Customer with Customer Id :- " + order.getCustomerId());

           for (Map.Entry<Integer, Integer> entry : order.getProducts().entrySet()) {
               int productId = entry.getKey();
               int productQuantity = entry.getValue();
               System.out.println( "Product Id :- "+ productId + " " +"Product Quantity:- " +productQuantity);
           }
       }
   }
}
