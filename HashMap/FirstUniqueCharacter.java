package HashMap;

import java.util.HashMap;

public class FirstUniqueCharacter {

    public static int firstUniqChar(String s) {

        // HashMap to store the frequency of each character
        HashMap<Character, Integer> map = new HashMap<>();

        // Count the frequency of every character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Find the first character with frequency 1
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.get(ch) == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        String s1 = "leetcode";
        String s2 = "loveleetcode";
        String s3 = "aabb";

        System.out.println(firstUniqChar(s1)); // 0
        System.out.println(firstUniqChar(s2)); // 2
        System.out.println(firstUniqChar(s3)); // -1
    }
}
