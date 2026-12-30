package dsa.twopointer.questions.`fast&slowPointers`

/*
 * LeetCode 26: Remove Duplicates from Sorted Array
 * Difficulty: Easy
 *
 * PROBLEM:
 * Given an integer array nums sorted in non-decreasing order,
 * remove duplicates in-place so that each distinct element
 * appears exactly once.
 *
 * Return the number of distinct elements (k).
 *
 * RULES:
 * 1. Modify the original array (in-place).
 * 2. Keep each distinct element only once.
 * 3. The first k elements must contain all distinct elements.
 * 4. Elements must remain in sorted order.
 * 5. Elements beyond index k - 1 are not important.
 * 6. Return k, not the modified array.
 *
 * EXAMPLES:
 *
 * Example 1:
 * Input:  nums = [1, 1, 2]
 * Output: 2
 * Array:  [1, 2, _]
 *
 * Example 2:
 * Input:  nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
 * Output: 5
 * Array:  [0, 1, 2, 3, 4, _, _, _, _, _]
 *
 * CONSTRAINTS:
 * 1 <= nums.length <= 30,000
 * -100 <= nums[i] <= 100
 * nums is sorted in non-decreasing order.
 *
 * EXPECTED APPROACH:
 * Two Pointers (Fast & Slow Pointers)
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */


private class RemoveDuplicatesSolution3 {
    fun removeDuplicates(nums: IntArray): Int {
        var write = 1

        for ( read in 1 until nums.size)
        {
            if (nums[read]!=nums[write-1])
            {
                nums[write] = nums[read]
                write++
            }
        }

        return  write

    }

}

fun main() {
    val solution = RemoveDuplicatesSolution3()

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