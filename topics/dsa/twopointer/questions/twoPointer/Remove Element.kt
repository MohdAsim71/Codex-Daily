package dsa.twopointer.questions.twoPointer

/*
 * LeetCode 27: Remove Element
 * Difficulty: Easy
 *
 * PROBLEM:
 * Given an integer array nums and an integer val,
 * remove all occurrences of val from nums in-place.
 *
 * Return the number of elements (k) that are not equal to val.
 *
 * RULES:
 * 1. Modify the original array (in-place).
 * 2. Remove all occurrences of val.
 * 3. The first k elements must contain all elements
 *    that are not equal to val.
 * 4. The order of elements can be changed.
 * 5. Elements beyond index k - 1 are not important.
 * 6. Return k, not the modified array.
 *
 * EXAMPLES:
 *
 * Example 1:
 * Input:  nums = [3, 2, 2, 3], val = 3
 * Output: 2
 * Array:  [2, 2, _, _]
 *
 * Example 2:
 * Input:  nums = [0, 1, 2, 2, 3, 0, 4, 2], val = 2
 * Output: 5
 * Array:  [0, 1, 4, 0, 3, _, _, _]
 *
 * CONSTRAINTS:
 * 0 <= nums.length <= 100
 * 0 <= nums[i] <= 50
 * 0 <= val <= 100
 *
 * EXPECTED APPROACH:
 * Two Pointers
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */

private class RemoveElementSolution {
    fun removeElement(nums: IntArray, target: Int): Int {

        var write = 0
        for (read in nums.indices) {
            if (target != nums[read]) {
                nums[write] = nums[read]
                write++
            }
        }
        return write
    }
}

fun main() {
    val solution = RemoveElementSolution()

// Test 1
    val nums1 = intArrayOf(3, 2, 2, 3)
    val k1 = solution.removeElement(nums1, 3)
    println("k = $k1, nums = ${nums1.contentToString()}")
// Expected: k = 2, nums = [2, 2, _, _]
// Test 2
    val nums2 = intArrayOf(0, 1, 2, 2, 3, 0, 4, 2)
    val k2 = solution.removeElement(nums2, 2)
    println("k = $k2, nums = ${nums2.contentToString()}")
// Expected: k = 5, nums = [0, 1, 3, 0, 4, ...]
// Test 3
    val nums3 = intArrayOf(1)
    val k3 = solution.removeElement(nums3, 1)
    println("k = $k3, nums = ${nums3.contentToString()}")
// Expected: k = 0, nums = []
// Test 4
    val nums4 = intArrayOf(1, 2, 3, 4)
    val k4 = solution.removeElement(nums4, 5)
    println("k = $k4, nums = ${nums4.contentToString()}")
// Expected: k = 4, nums = [1, 2, 3, 4]

}