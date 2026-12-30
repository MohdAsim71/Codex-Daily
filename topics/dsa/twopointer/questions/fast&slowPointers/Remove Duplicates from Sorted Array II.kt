package dsa.twopointer.questions.`fast&slowPointers`

/*
 * LeetCode 80: Remove Duplicates from Sorted Array II
 * Difficulty: Medium
 *
 * PROBLEM:
 * Given an integer array nums sorted in non-decreasing order,
 * remove duplicates in-place such that each unique element
 * appears at most twice.
 *
 * Return the number of elements (k) after removing extra duplicates.
 *
 * RULES:
 * 1. Modify the original array (in-place).
 * 2. Each unique element can appear at most twice.
 * 3. The first k elements must contain the valid elements.
 * 4. Maintain the relative order of elements.
 * 5. Elements beyond index k - 1 are not important.
 * 6. Do not allocate another array.
 * 7. Return k, not the modified array.
 *
 * EXAMPLES:
 *
 * Example 1:
 * Input:  nums = [1, 1, 1, 2, 2, 3]
 * Output: 5
 * Array:  [1, 1, 2, 2, 3, _]
 *
 * Example 2:
 * Input:  nums = [0, 0, 1, 1, 1, 1, 2, 3, 3]
 * Output: 7
 * Array:  [0, 0, 1, 1, 2, 3, 3, _, _]
 *
 * CONSTRAINTS:
 * 1 <= nums.length <= 30,000
 * -10,000 <= nums[i] <= 10,000
 * nums is sorted in non-decreasing order.
 *
 * EXPECTED APPROACH:
 * Two Pointers (Fast & Slow Pointers)
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */


private class RemoveDuplicatesSolution2 {
    fun removeDuplicates(nums: IntArray): Int {
        if (nums.size <= 2) return nums.size

        var write = 2

        for (read in 2 until nums.size) {

            if (nums[read] != nums[write - 2]) {

                nums[write] = nums[read]

                write++

            }

        }

        return write

    }

}

fun main() {
    val solution = RemoveDuplicatesSolution2()

// Test 1
    val nums1 = intArrayOf(1, 1, 1, 2, 2, 3)
    val k1 = solution.removeDuplicates(nums1)
    println("k = $k1, nums = ${nums1.contentToString()}")
// Expected: k = 5, nums = [1, 1, 2, 2, 3, ...]
// Test 2
    val nums2 = intArrayOf(0, 0, 1, 1, 1, 1, 2, 3, 3)
    val k2 = solution.removeDuplicates(nums2)
    println("k = $k2, nums = ${nums2.contentToString()}")
// Expected: k = 7, nums = [0, 0, 1, 1, 2, 3, 3, ...]
// Test 3
    val nums3 = intArrayOf(1, 1)
    val k3 = solution.removeDuplicates(nums3)
    println("k = $k3, nums = ${nums3.contentToString()}")
// Expected: k = 2, nums = [1, 1]

}