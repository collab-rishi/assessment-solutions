/**
 * Problem: Search in Rotated Sorted Array
 * Given a rotated sorted array nums and a target, return the index of target or -1 if not found.
 * Must run in O(log n) time.
 *
 * Approach:
 * - Modified binary search:
 *   - Check which half is sorted.
 *   - Determine if target is in that half, else search the other half.
 * - Repeat until target found or search space is empty.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[start] <= nums[mid]) {
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } 
            // Right half is sorted
            else {
                if (target > nums[mid] && target <= nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }
}
