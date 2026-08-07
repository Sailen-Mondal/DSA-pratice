import java.util.Arrays;

/**
 * Find the maximum and minimum elements in an array.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) (excluding the returned array)
 */
public class MaxMin {

    /**
     * Returns an array containing:
     * result[0] -> Maximum element
     * result[1] -> Minimum element
     */
    public int[] findMaxMin(int[] numbers) {

        // Handle invalid input
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        // Initialize with the smallest and largest possible integer values
        int maximum = Integer.MIN_VALUE;
        int minimum = Integer.MAX_VALUE;

        // Traverse the array only once
        for (int number : numbers) {

            // Update maximum element
            if (number > maximum) {
                maximum = number;
            }

            // Update minimum element
            if (number < minimum) {
                minimum = number;
            }
        }

        // Return both values in a single array
        return new int[]{maximum, minimum};
    }

    public static void main(String[] args) {

        int[] numbers = {19, 34, 33, 97, 11, 8, 1};

        MaxMin solution = new MaxMin();

        int[] result = solution.findMaxMin(numbers);

        System.out.println("Array           : " + Arrays.toString(numbers));
        System.out.println("Maximum Element : " + result[0]);
        System.out.println("Minimum Element : " + result[1]);
    }
}