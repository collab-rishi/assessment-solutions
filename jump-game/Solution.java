/**
 * Problem: Jump Game
 * Given an array nums where nums[i] is the maximum jump length from index i,
 * determine if you can reach the last index starting from index 0.
 *
 * Approach:
 * - Greedy backward traversal:
 *   - Start from the last index as the "target position" (fp).
 *   - Move backward and check if current index can reach the target.
 *   - Update target if current index can reach it.
 * - If we reach index 0 as the target, return true.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int target = n - 1;

        for (int i = n - 2; i >= 0; i--) {
            if (i + nums[i] >= target) {
                target = i;
            }
        }

        return target == 0;
    }
}
