/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.constants;

public class Person1Test {
    
    public static void main(String[] args) {
        IdGenerator ids = new IdGenerator();

        Product p1 = new Product(ids.nextProductId(), "Laptop", "Electronics", 15000, 3);
        Product p2 = new Product(ids.nextProductId(), "Mouse", "Electronics", 500, 0);

        System.out.println(p1);
        System.out.println(p2);

        OrderItem[] orderItems = {
            new OrderItem(p1.getProductId(), p1.getName(), 1, p1.getPrice())
        };
        p1.reduceStock(1);

        Order order = new Order(ids.nextOrderId(), orderItems);
        order.printReceipt();

        System.out.println("Next Product ID: " + ids.peekNextProductId());
        System.out.println("Next Order ID: " + ids.peekNextOrderId());
    }
}

