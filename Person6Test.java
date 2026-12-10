/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.constants;

public class Person6Test {

    public static void main(String[] args) {
        ProductHashTable hashTable = new ProductHashTable();

        System.out.println("Initial count: " + hashTable.count());
        System.out.println("Search missing (1001): " + hashTable.search(1001));
        System.out.println("Remove missing (1001): " + hashTable.remove(1001));

        // 1001 % 11 == 0 and 1012 % 11 == 0 (collision on Bucket 0)
        Product p1001 = new Product(1001, "Laptop", "Electronics", 15000, 4);
        Product p1012 = new Product(1012, "Keyboard", "Accessories", 800, 10);
        Product p1003 = new Product(1003, "Mouse", "Accessories", 500, 7);

        hashTable.insert(p1001);
        hashTable.insert(p1012);
        hashTable.insert(p1003);

        System.out.println("\nCount after inserting 3 items: " + hashTable.count());
        hashTable.display();

        // Verify same object reference is returned (==)
        Product found1001 = hashTable.search(1001);
        Product found1012 = hashTable.search(1012);
        System.out.println("\nSame reference for 1001? " + (found1001 == p1001));
        System.out.println("Same reference for 1012? " + (found1012 == p1012));
        System.out.println("Contains 1003? " + hashTable.contains(1003));

        // Remove head of chain (1012 was added after 1001, so 1012 is at the head of Bucket 0)
        System.out.println("\nRemoving 1012 (head of Bucket 0): " + hashTable.remove(1012));
        System.out.println("Count after removing 1012: " + hashTable.count());
        System.out.println("Search 1012 after removal: " + hashTable.search(1012));
        System.out.println("Search 1001 still works? " + (hashTable.search(1001) == p1001));

        // Remove another item and display table
        System.out.println("\nRemoving 1001: " + hashTable.remove(1001));
        System.out.println("Removing 1003: " + hashTable.remove(1003));
        System.out.println("Final count: " + hashTable.count());
        hashTable.display();
    }
}

