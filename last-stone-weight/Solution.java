import java.util.PriorityQueue;
import java.util.Collections;

/**
 * Problem: Last Stone Weight
 * Given an array of stones where each stone has a positive integer weight,
 * repeatedly smash the two heaviest stones:
 * - If they are equal, both are destroyed.
 * - If they are unequal, the remaining stone has weight |y - x|.
 * Return the weight of the last remaining stone (or 0 if none remain).
 *
 * Approach:
 * - Use a max-heap to always get the two heaviest stones.
 * - Process until at most one stone remains.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // Add all stones to max-heap
        for (int stone : stones) {
            maxHeap.add(stone);
        }

        // Smash stones until 0 or 1 stone remains
        while (maxHeap.size() > 1) {
            int y = maxHeap.poll();
            int x = maxHeap.poll();

            if (y != x) {
                maxHeap.add(y - x);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }
}
