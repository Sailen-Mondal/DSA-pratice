package List;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {

    public static void listDemo() {

        // Declaration
        List<Integer> list = new ArrayList<>();

        // =========================
        // Adding Elements
        // =========================

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("After add(): " + list);

        // Add at a specific index
        list.add(1, 15);

        System.out.println("After add(index, element): " + list);

        // =========================
        // Accessing Elements
        // =========================

        System.out.println("Element at index 2: " + list.get(2));

        // =========================
        // Updating Elements
        // =========================

        list.set(2, 25);

        System.out.println("After set(): " + list);

        // =========================
        // Removing Elements
        // =========================

        // Remove by index
        list.remove(0);

        System.out.println("After remove(index): " + list);

        // Remove by value
        list.remove(Integer.valueOf(20));

        System.out.println("After remove(value): " + list);

        // =========================
        // Searching
        // =========================

        System.out.println("Contains 25? " + list.contains(25));

        System.out.println("Index of 25: " + list.indexOf(25));

        // Duplicate example
        list.add(25);

        System.out.println("Last index of 25: " + list.lastIndexOf(25));

        // =========================
        // Size & Empty
        // =========================

        System.out.println("Size: " + list.size());

        System.out.println("Is Empty? " + list.isEmpty());

        // =========================
        // Traversing
        // =========================

        System.out.print("Using for loop: ");

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }

        System.out.println();

        System.out.print("Using for-each loop: ");

        for (int num : list) {
            System.out.print(num + " ");
        }

        System.out.println();

        // =========================
        // Clearing List
        // =========================

        list.clear();

        System.out.println("After clear(): " + list);

        System.out.println("Is Empty? " + list.isEmpty());
    }

    public static void main(String[] args) {
        listDemo();
    }
}