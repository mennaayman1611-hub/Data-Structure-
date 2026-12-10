/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.constants;

/**
 *
 * @author DELL
 */
public class IdGenerator {
    
    private int nextProductId;
    private int nextOrderId;

    public IdGenerator() {
        this.nextProductId = Constants.FIRST_PRODUCT_ID;
        this.nextOrderId = Constants.FIRST_ORDER_ID;
    }

    public int nextProductId() {
        return nextProductId++;
    }

    public int nextOrderId() {
        return nextOrderId++;
    }

    public int peekNextProductId() {
        return nextProductId;
    }

    public int peekNextOrderId() {
        return nextOrderId;
    }

}
