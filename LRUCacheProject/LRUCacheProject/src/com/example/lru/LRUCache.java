package com.example.lru;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> cache = new HashMap<>();
    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    public LRUCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }

        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {
        Node node = cache.get(key);

        if (node == null) {
            return -1;
        }

        remove(node);
        addToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = cache.get(key);

        if (node != null) {
            node.value = value;
            remove(node);
            addToFront(node);
            return;
        }

        if (cache.size() == capacity) {
            Node leastRecentlyUsed = tail.prev;
            remove(leastRecentlyUsed);
            cache.remove(leastRecentlyUsed.key);
        }

        Node newNode = new Node(key, value);
        addToFront(newNode);
        cache.put(key, newNode);
    }

    public void display() {
        Node current = head.next;

        while (current != tail) {
            System.out.print(current.key + ":" + current.value + " ");
            current = current.next;
        }

        System.out.println();
    }
}
