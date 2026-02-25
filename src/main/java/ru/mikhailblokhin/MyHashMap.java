package ru.mikhailblokhin;

import java.util.*;

public class MyHashMap<K, V> {

    private Node<K, V>[] table;

    private int size;

    private static final int DEFAULT_INITIAL_CAPACITY = 16;

    private static final double LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = (Node<K, V>[]) new Node[DEFAULT_INITIAL_CAPACITY];
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public V get(K key) {
        int index = getIndex(key, table.length);
        Node<K, V> node = table[index];
        while (node != null) {
            if (key.equals(node.key)) {
                return node.value;
            }
            node = node.next;
        }
        return null;
    }

    public V put(K key, V value) {
        if (size >= table.length * LOAD_FACTOR) {
            resize();
        }
        V oldValue = put(key, value, table);
        if (oldValue == null) {
            size++;
        }
        return oldValue;
    }

    public V remove(K key) {
        int index = getIndex(key, table.length);
        Node<K, V> node = table[index];
        if (node != null && key.equals(node.key)) {
            table[index] = node.next;
            size--;
            return node.value;
        } else {
            while (node != null) {
                if (node.next == null) {
                    return null;
                }
                if (key.equals(node.next.key)) {
                    V oldValue = node.next.value;
                    node.next = node.next.next;
                    size--;
                    return oldValue;
                }
                node = node.next;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    public void clear() {
        table = (Node<K, V>[]) new Node[DEFAULT_INITIAL_CAPACITY];
        size = 0;
    }

    public Set<K> keySet() {
        Set<K> set = new HashSet<>();
        for (Node<K, V> node : table) {
            while (node != null) {
                set.add(node.key);
                node = node.next;
            }
        }
        return set;
    }

    public Collection<V> values() {
        Collection<V> values = new ArrayList<>();
        for (Node<K, V> node : table) {
            while (node != null) {
                values.add(node.value);
                node = node.next;
            }
        }
        return values;
    }

    private void resize() {
        @SuppressWarnings("unchecked")
        Node<K, V>[] newTable = (Node<K, V>[]) new Node[table.length * 2];
        for (Node<K, V> node : table) {
            while (node != null) {
                put(node.key, node.value, newTable);
                node = node.next;
            }
        }
        table = newTable;
    }

    private V put(K key, V value, Node<K, V>[] array) {
        int index = getIndex(key, array.length);
        Node<K, V> node = array[index];
        if (node == null) {
            array[index] = new Node<>(key, value);
            return null;
        }
        while (true) {
            if (key.equals(node.key)) {
                V oldValue = node.value;
                node.value = value;
                return oldValue;
            }
            if (node.next == null) {
                node.next = new Node<>(key, value);
                return null;
            }
            node = node.next;
        }
    }

    private int getIndex(K key, int arrayLength) {
        return Math.abs(key.hashCode() % arrayLength);
    }

    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}