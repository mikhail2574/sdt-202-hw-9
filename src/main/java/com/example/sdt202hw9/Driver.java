package com.example.sdt202hw9;

import com.example.sdt202hw9.BinarySearchST;

public class Driver {

    public static void main(String[] args) {
        BinarySearchST<String, Integer> st = new BinarySearchST<>();

        System.out.println("=== Ordered Symbol Table Driver ===");
        System.out.println("Initially empty: " + st.isEmpty());
        System.out.println("Initial size: " + st.size());
        System.out.println();

        st.put("S", 19);
        st.put("E", 5);
        st.put("A", 1);
        st.put("R", 18);
        st.put("C", 3);
        st.put("H", 8);
        st.put("X", 24);
        st.put("M", 13);
        st.put("P", 16);
        st.put("L", 12);

        System.out.println("After inserts: " + st.debugTable());
        System.out.println("Size: " + st.size());
        System.out.println("Get A: " + st.get("A"));
        System.out.println("Get Z: " + st.get("Z"));
        System.out.println("Contains E: " + st.contains("E"));
        System.out.println("Contains Z: " + st.contains("Z"));
        System.out.println("Min: " + st.min());
        System.out.println("Max: " + st.max());
        System.out.println("Floor of G: " + st.floor("G"));
        System.out.println("Ceiling of G: " + st.ceiling("G"));
        System.out.println("Rank of H: " + st.rank("H"));
        System.out.println("Rank of G: " + st.rank("G"));
        System.out.println("Select 0: " + st.select(0));
        System.out.println("Select 4: " + st.select(4));
        System.out.println();

        System.out.print("All keys: ");
        for (String key : st.keys()) {
            System.out.print(key + " ");
        }
        System.out.println();

        System.out.print("Keys from C to R: ");
        for (String key : st.keys("C", "R")) {
            System.out.print(key + " ");
        }
        System.out.println();

        System.out.println("Range size [C..R]: " + st.size("C", "R"));
        System.out.println();

        st.put("E", 500);
        System.out.println("After updating E: " + st.debugTable());

        st.put("H", null);
        System.out.println("After put(H, null) -> delete H: " + st.debugTable());

        st.delete("A");
        System.out.println("After delete(A): " + st.debugTable());

        st.deleteMin();
        System.out.println("After deleteMin(): " + st.debugTable());

        st.deleteMax();
        System.out.println("After deleteMax(): " + st.debugTable());

        System.out.println("Final size: " + st.size());
        System.out.println("Is empty at the end: " + st.isEmpty());
    }
}
