import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Longest Substring Without Repeating Characters
 * Given a string, find the length of the longest substring without repeating characters.
 *
 * Approach:
 * - Use sliding window with two pointers.
 * - Hash map keeps track of last seen index of characters.
 * - Move the start of the window forward when a duplicate is found.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, charset))
 */

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int start = 0;
        int maxLen = 0;
        Map<Character, Integer> lastSeen = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            // If character was seen inside current window, move start forward
            if (lastSeen.containsKey(ch) && lastSeen.get(ch) >= start) {
                start = lastSeen.get(ch) + 1;
            }

            lastSeen.put(ch, i);
            maxLen = Math.max(maxLen, i - start + 1);
        }

        return maxLen;
    }
}
