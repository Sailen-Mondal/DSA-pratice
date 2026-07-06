package List;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        // Adding
        list.add(10);
        list.add(20);
        list.add(30);

        // Insert
        list.add(1, 15);

        // Access
        System.out.println("Element at index 2: " + list.get(2));

        // Update
        list.set(2, 25);

        // Search
        System.out.println("Contains 30? " + list.contains(30));

        // Remove by index
        list.remove(0);

        // Remove by value
        list.remove(Integer.valueOf(30));

        // Reserve capacity
        list.ensureCapacity(50);

        // Create a copy (instead of clone())
        ArrayList<Integer> copy = new ArrayList<>(list);

        // Reduce unused capacity
        list.trimToSize();

        System.out.println("Original : " + list);
        System.out.println("Copy     : " + copy);
    }
}