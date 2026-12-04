package com.example.lru;

public class Main {
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);
        System.out.print("Cache: ");
        cache.display();

        System.out.println("Get 1: " + cache.get(1));
        System.out.print("Cache after accessing 1: ");
        cache.display();

        cache.put(4, 40);
        System.out.print("Cache after inserting 4: ");
        cache.display();

        System.out.println("Get 2: " + cache.get(2));
    }
}
