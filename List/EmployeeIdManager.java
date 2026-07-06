package List;

import java.util.ArrayList;

public class EmployeeIdManager {

    public static void idManager() {

        ArrayList<Integer> list = new ArrayList<>(10);

        // Add IDs
        for (int i = 101; i <= 105; i++) {
            list.add(i);
        }

        // Insert
        list.add(2, 999);

        // Replace 104 with 500
        list.set(4, 500);

        // Remove value 102
        list.remove(Integer.valueOf(102));

        // Create a copy (instead of clone())
        ArrayList<Integer> copy = new ArrayList<>(list);

        // Trim unused capacity
        list.trimToSize();

        System.out.println("Original : " + list);
        System.out.println("Copy     : " + copy);
        System.out.println("Size     : " + list.size());
    }

    public static void main(String[] args) {
        idManager();
    }
}