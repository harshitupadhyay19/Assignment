package org.example;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();
        OrderDAO orderDAO = new OrderDAO();

        // Create Customer
        Customer c = new Customer();
        c.setCustomerName("Shitlu");
        c.setEmail("shit@gmail.com");
        c.setGender("Female");
        c.setPhone(9876543210L);
        c.setRegistrationDate(LocalDate.now());

        // Create Order
        Order o = new Order();
        o.setOrderNumber("ORD101");
        o.setProductName("Laptop");
        o.setQuantity(1);
        o.setPrice(70000);
        o.setOrderDate(LocalDate.now());

        c.setOrder(o);

        // Insert
        customerDAO.insertCustomer(c);

        // Fetch order
        Order fetchedOrder = orderDAO.getOrderById(1);

        if (fetchedOrder != null) {
            System.out.println("Order Product: " + fetchedOrder.getProductName());
        }

        // Question 4: Fetch customer by email
        Customer fetchedCustomer = customerDAO.getCustomerByEmail("shit@gmail.com");

        if (fetchedCustomer != null) {
            System.out.println("Customer Found:");
            System.out.println("Name: " + fetchedCustomer.getCustomerName());
            System.out.println("Email: " + fetchedCustomer.getEmail());
        }
    }
}