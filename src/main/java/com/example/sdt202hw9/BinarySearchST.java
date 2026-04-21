package com.example.sdt202hw9;

import com.example.sdt202hw9.OrderedSymbolTable;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class BinarySearchST<Key extends Comparable<Key>, Value>
        implements OrderedSymbolTable<Key, Value> {

    private static final int DEFAULT_CAPACITY = 2;

    private Key[] keys;
    private Value[] values;
    private int n;

    @SuppressWarnings("unchecked")
    public BinarySearchST() {
        this.keys = (Key[]) new Comparable[DEFAULT_CAPACITY];
        this.values = (Value[]) new Object[DEFAULT_CAPACITY];
        this.n = 0;
    }

    @SuppressWarnings("unchecked")
    public BinarySearchST(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.keys = (Key[]) new Comparable[capacity];
        this.values = (Value[]) new Object[capacity];
        this.n = 0;
    }

    @Override
    public void put(Key key, Value value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        if (value == null) {
            delete(key);
            return;
        }

        int i = rank(key);

        if (i < n && keys[i].compareTo(key) == 0) {
            values[i] = value;
            return;
        }

        if (n == keys.length) {
            resize(keys.length * 2);
        }

        for (int j = n; j > i; j--) {
            keys[j] = keys[j - 1];
            values[j] = values[j - 1];
        }

        keys[i] = key;
        values[i] = value;
        n++;
    }

    @Override
    public Value get(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        if (isEmpty()) {
            return null;
        }

        int i = rank(key);
        if (i < n && keys[i].compareTo(key) == 0) {
            return values[i];
        }

        return null;
    }

    @Override
    public void delete(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        if (isEmpty()) {
            return;
        }

        int i = rank(key);
        if (i == n || keys[i].compareTo(key) != 0) {
            return;
        }

        for (int j = i; j < n - 1; j++) {
            keys[j] = keys[j + 1];
            values[j] = values[j + 1];
        }

        n--;
        keys[n] = null;
        values[n] = null;

        if (n > 0 && n == keys.length / 4) {
            resize(keys.length / 2);
        }
    }

    @Override
    public boolean contains(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }
        return get(key) != null;
    }

    @Override
    public boolean isEmpty() {
        return n == 0;
    }

    @Override
    public int size() {
        return n;
    }

    @Override
    public Key min() {
        if (isEmpty()) {
            throw new NoSuchElementException("Symbol table is empty.");
        }
        return keys[0];
    }

    @Override
    public Key max() {
        if (isEmpty()) {
            throw new NoSuchElementException("Symbol table is empty.");
        }
        return keys[n - 1];
    }

    @Override
    public Key floor(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }
        if (isEmpty()) {
            throw new NoSuchElementException("Symbol table is empty.");
        }

        int i = rank(key);

        if (i < n && keys[i].compareTo(key) == 0) {
            return keys[i];
        }
        if (i == 0) {
            return null;
        }
        return keys[i - 1];
    }

    @Override
    public Key ceiling(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }
        if (isEmpty()) {
            throw new NoSuchElementException("Symbol table is empty.");
        }

        int i = rank(key);
        if (i == n) {
            return null;
        }
        return keys[i];
    }

    @Override
    public int rank(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        int lo = 0;
        int hi = n - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = key.compareTo(keys[mid]);

            if (cmp < 0) {
                hi = mid - 1;
            } else if (cmp > 0) {
                lo = mid + 1;
            } else {
                return mid;
            }
        }

        return lo;
    }

    @Override
    public Key select(int k) {
        if (k < 0 || k >= n) {
            throw new IllegalArgumentException("Rank is out of bounds.");
        }
        return keys[k];
    }

    @Override
    public void deleteMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Symbol table is empty.");
        }
        delete(min());
    }

    @Override
    public void deleteMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Symbol table is empty.");
        }
        delete(max());
    }

    @Override
    public int size(Key lo, Key hi) {
        if (lo == null || hi == null) {
            throw new IllegalArgumentException("Bounds cannot be null.");
        }
        if (lo.compareTo(hi) > 0) {
            return 0;
        }

        if (contains(hi)) {
            return rank(hi) - rank(lo) + 1;
        }
        return rank(hi) - rank(lo);
    }

    @Override
    public Iterable<Key> keys(Key lo, Key hi) {
        if (lo == null || hi == null) {
            throw new IllegalArgumentException("Bounds cannot be null.");
        }

        LinkedList<Key> queue = new LinkedList<>();

        if (lo.compareTo(hi) > 0) {
            return queue;
        }

        for (int i = rank(lo); i < rank(hi); i++) {
            queue.add(keys[i]);
        }
        if (contains(hi)) {
            queue.add(keys[rank(hi)]);
        }

        return queue;
    }

    @Override
    public Iterable<Key> keys() {
        if (isEmpty()) {
            return new LinkedList<>();
        }
        return keys(min(), max());
    }

    public String debugTable() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(keys[i]).append("=").append(values[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    public int capacity() {
        return keys.length;
    }

    public Key keyAt(int index) {
        if (index < 0 || index >= n) {
            throw new IllegalArgumentException("Index is out of bounds.");
        }
        return keys[index];
    }

    public Value valueAt(int index) {
        if (index < 0 || index >= n) {
            throw new IllegalArgumentException("Index is out of bounds.");
        }
        return values[index];
    }

    @SuppressWarnings("unchecked")
    private void resize(int capacity) {
        Key[] newKeys = (Key[]) new Comparable[capacity];
        Value[] newValues = (Value[]) new Object[capacity];

        for (int i = 0; i < n; i++) {
            newKeys[i] = keys[i];
            newValues[i] = values[i];
        }

        keys = newKeys;
        values = newValues;
    }
}
