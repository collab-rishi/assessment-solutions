import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Two Sum
 * Given an array nums and an integer target, return indices of the two numbers
 * such that they add up to target.
 *
 * Approach:
 * - Use a HashMap to store numbers and their indices.
 * - For each number, check if (target - number) exists in the map.
 * - Return the pair of indices when found.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{ map.get(complement), i };
            }
            map.put(nums[i], i);
        }

        // As per problem statement, this line should never be reached.
        return new int[]{ -1, -1 };
    }
}
