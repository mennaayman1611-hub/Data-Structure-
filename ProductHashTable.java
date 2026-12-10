package com.mycompany.constants;

public class ProductHashTable {

    private HashNode[] table;
    private int count;

    public ProductHashTable() {
        this.table = new HashNode[Constants.HASH_BUCKETS];
        this.count = 0;
    }

    public int hash(int productId) {
        int bucket = productId % Constants.HASH_BUCKETS;
        if (bucket < 0) {
            bucket += Constants.HASH_BUCKETS;
        }
        return bucket;
    }

    public void insert(Product p) {
        if (p == null) {
            return;
        }
        int idx = hash(p.getProductId());
        HashNode curr = table[idx];

        while (curr != null) {
            if (curr.product != null && curr.product.getProductId() == p.getProductId()) {
                curr.product = p;
                return;
            }
            curr = curr.next;
        }

        HashNode newNode = new HashNode(p);
        newNode.next = table[idx];
        table[idx] = newNode;
        count++;
    }

    public Product search(int productId) {
        int idx = hash(productId);
        HashNode curr = table[idx];
        while (curr != null) {
            if (curr.product != null && curr.product.getProductId() == productId) {
                return curr.product;
            }
            curr = curr.next;
        }
        return null;
    }

    public boolean contains(int productId) {
        return search(productId) != null;
    }

    public boolean remove(int productId) {
        int idx = hash(productId);
        HashNode curr = table[idx];
        HashNode prev = null;

        while (curr != null) {
            if (curr.product != null && curr.product.getProductId() == productId) {
                if (prev == null) {
                    table[idx] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                count--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public int count() {
        return count;
    }

    public void display() {
        for (int i = 0; i < table.length; i++) {
            System.out.print("Bucket " + i + ": ");
            HashNode curr = table[i];
            while (curr != null) {
                int id = (curr.product != null) ? curr.product.getProductId() : -1;
                System.out.print("[" + id + "] -> ");
                curr = curr.next;
            }
            System.out.println("null");
        }
    }
}
