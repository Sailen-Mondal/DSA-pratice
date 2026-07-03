package HashMap;

import java.util.HashMap;

public class IsomorphicStrings {

    public static boolean isIsomorphic(String s, String t) {

        // Base Case: Lengths must be equal.
        if (s.length() != t.length()) {
            return false;
        }

        // s -> t mapping
        HashMap<Character, Character> mapST = new HashMap<>();

        // t -> s mapping (prevents many-to-one mapping)
        HashMap<Character, Character> mapTS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            char charS = s.charAt(i);
            char charT = t.charAt(i);

            // Existing mapping must remain consistent.
            if (mapST.containsKey(charS) && mapST.get(charS) != charT) {
                return false;
            }

            // Reverse mapping must also remain consistent.
            if (mapTS.containsKey(charT) && mapTS.get(charT) != charS) {
                return false;
            }

            // Store current mappings.
            mapST.put(charS, charT);
            mapTS.put(charT, charS);
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isIsomorphic("egg", "add"));       // true
        System.out.println(isIsomorphic("foo", "bar"));       // false
        System.out.println(isIsomorphic("paper", "title"));   // true
        System.out.println(isIsomorphic("ab", "aa"));         // false
    }
}