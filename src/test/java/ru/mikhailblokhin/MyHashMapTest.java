package ru.mikhailblokhin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyHashMapTest {

    private MyHashMap<String, Integer> map;

    @BeforeEach
    public void setUp() {
        map = new MyHashMap<>();
    }

    @Test
    public void whenPut100ElementsThenSizeBecome100() {
        for (int i = 0; i < 100; i++) {
            String key = "Name" + i + "LastName" + i;
            int value = i;
            map.put(key, value);
        }
        assertEquals(100, map.size());
    }

    @Test
    public void whenPut100ElementsWith10DifferentKeysThenSize10() {
        for (int i = 0; i < 100; i++) {
            int index = i % 10;
            String key = "Name" + index + "LastName" + index;
            int value = index;
            map.put(key, value);
        }
        assertEquals(10, map.size());
    }

    @Test
    public void removeReturnTrueOnlyOnce() {
        for (int i = 0; i < 10; i++) {
            String key = "Name" + i + "LastName" + i;
            int value = i;
            map.put(key, value);
        }
        assertEquals(10, map.size());

        String elementForDeleting = "Name5LastName5";
        assertEquals(5, map.remove(elementForDeleting));
        assertEquals(9, map.size());
        assertNull(map.remove(elementForDeleting));
    }

    @Test
    public void countOfKeysMustBeEqualsToCountOfValues() {
        for (int i = 0; i < 100; i++) {
            String key = "Name" + i + "LastName" + i;
            int value = i;
            map.put(key, value);
        }
        assertEquals(100, map.size());
        assertEquals(100, map.keySet().size());
        assertEquals(100, map.values().size());
    }

    @Test
    public void methodGetMustReturnRightValue() {
        for (int i = 0; i < 100; i++) {
            String key = "Name" + i + "LastName" + i;
            int value = i;
            map.put(key, value);
        }
        String key = "Name50LastName50";
        Integer value = map.get(key);
        assertEquals(50, value);
    }

    @Test
    public void ifClearThenIsEmptyIsTrue() {
        for (int i = 0; i < 10; i++) {
            String key = "Name" + i + "LastName" + i;
            int value = i;
            map.put(key, value);
        }
        map.clear();
        assertTrue(map.isEmpty());
    }
}