package HashMap;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumUsingHashMap {

    public static int[] twoSum(int[] nums, int target) {

        // HashMap to store: Value -> Index
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int reqElement = target - nums[i];

            // If the required element is already present,
            // return the indices of the pair.
            if (map.containsKey(reqElement)) {
                int j = map.get(reqElement);
                return new int[]{j, i};
            }

            // Store the current element and its index.
            map.put(nums[i], i);
        }

        // Edge case: According to the problem, this will never occur.
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;

        int[] nums2 = {3, 2, 4};
        int target2 = 6;

        int[] nums3 = {3, 3};
        int target3 = 6;

        System.out.println(Arrays.toString(twoSum(nums1, target1))); // [0, 1]
        System.out.println(Arrays.toString(twoSum(nums2, target2))); // [1, 2]
        System.out.println(Arrays.toString(twoSum(nums3, target3))); // [0, 1]
    }
}
