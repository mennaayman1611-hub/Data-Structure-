package com.mycompany.constants;
    
    public class Person6Test {
    public static void main(String[] args) {
        ProductHashTable ht = new ProductHashTable();

        // 1. Empty table checks
        System.out.println("Empty count == 0: " + (ht.count() == 0));
        System.out.println("Empty search == null: " + (ht.search(1001) == null));
        System.out.println("Empty contains == false: " + (!ht.contains(1001)));
        System.out.println("Empty remove == false: " + (!ht.remove(1001)));

        // 2. Collision test: 1001 and 1012 both hash to bucket 0 (mod 11)
        Product p1001 = new Product(1001, "Laptop", "Electronics", 15000, 5);
        Product p1012 = new Product(1012, "Mouse", "Electronics", 500, 10);
        Product p1002 = new Product(1002, "Keyboard", "Electronics", 900, 7);

        ht.insert(p1001);
        ht.insert(p1012);
        ht.insert(p1002);

        System.out.println("Count after 3 inserts == 3: " + (ht.count() == 3));
        System.out.println("Same reference (==) for 1001: " + (ht.search(1001) == p1001));
        System.out.println("Same reference (==) for 1012: " + (ht.search(1012) == p1012));

        System.out.println("\n--- Display after inserts ---");
        ht.display();

        // 3. Remove head of chain (1012 was inserted after 1001, so 1012 is at head of bucket 0)
        System.out.println("\nRemove 1012 (head): " + ht.remove(1012));
        System.out.println("Contains 1012 after remove == false: " + (!ht.contains(1012)));
        System.out.println("Still finds 1001: " + (ht.search(1001) == p1001));
        System.out.println("Count after remove == 2: " + (ht.count() == 2));

        // 4. Remove non-existent ID
        System.out.println("Remove 9999 (absent) == false: " + (!ht.remove(9999)));
        System.out.println("Count still == 2: " + (ht.count() == 2));

        // 5. Remove remaining elements
        System.out.println("Remove 1001: " + ht.remove(1001));
        System.out.println("Remove 1002: " + ht.remove(1002));
        System.out.println("Final count == 0: " + (ht.count() == 0));

        System.out.println("\n--- Display after clearing ---");
        ht.display();
    }
}