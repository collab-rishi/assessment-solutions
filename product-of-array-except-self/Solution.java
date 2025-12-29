/**
 * Problem: Product of Array Except Self
 * Given an array nums, return an array output such that output[i] is 
 * the product of all elements in nums except nums[i].
 * Do not use division. Solve in O(n) time.
 *
 * Approach:
 * - Compute prefix product for each index and store in result array.
 * - Traverse from the end, maintaining suffix product and multiply with result.
 * - This gives product except self for each index in O(n) time and O(1) extra space.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) extra (ignoring result array)
 */

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;

        // Compute prefix products
        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] * nums[i - 1];
        }

        // Multiply with suffix products
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] = res[i] * suffix;
            suffix *= nums[i];
        }

        return res;
    }
}
