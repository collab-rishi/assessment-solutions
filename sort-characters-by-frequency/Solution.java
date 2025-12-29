import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Problem: Sort Characters by Frequency
 * Given a string s, return a string sorted in decreasing order of character frequency.
 *
 * Approach:
 * - Count frequency of each character using a HashMap.
 * - Sort characters by frequency in descending order.
 * - Build result string by repeating characters according to their frequency.
 *
 * Time Complexity: O(n + k log k), where k is number of unique characters
 * Space Complexity: O(n)
 */

class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Character> chars = new ArrayList<>(freq.keySet());

        chars.sort((a, b) -> freq.get(b) - freq.get(a));

        StringBuilder result = new StringBuilder();
        for (char c : chars) {
            int count = freq.get(c);
            for (int i = 0; i < count; i++) {
                result.append(c);
            }
        }

        return result.toString();
    }
}
