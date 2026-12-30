package dsa.twopointer.questions.twoPointer

/*
 * LeetCode 283: Move Zeroes
 * Difficulty: Easy
 *
 * PROBLEM:
 * Given an integer array nums, move all 0's to the end of the array
 * while maintaining the relative order of all non-zero elements.
 *
 * RULES:
 * 1. Modify the original array (in-place).
 * 2. Do not create a copy of the array.
 * 3. Move all zeros to the end.
 * 4. Maintain the relative order of non-zero elements.
 * 5. Minimize the total number of operations.
 *
 * EXAMPLES:
 *
 * Example 1:
 * Input:  nums = [0, 1, 0, 3, 12]
 * Output: [1, 3, 12, 0, 0]
 *
 * Example 2:
 * Input:  nums = [0]
 * Output: [0]
 *
 * CONSTRAINTS:
 * 1 <= nums.length <= 10^4
 * -2^31 <= nums[i] <= 2^31 - 1
 *
 * FOLLOW-UP:
 * Could you minimize the total number of operations performed?
 *
 * EXPECTED APPROACH:
 * Two Pointers (Fast & Slow Pointers)
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */


private class RemoveZeroSolution {
    fun moveZeroes(nums: IntArray): Int {
        var write = 0

        for (read in nums.indices)
        {
            if (nums[read]!= 0)
            {
                var temp = nums[write]
                nums[write] = nums[read]
                nums[read] = temp
                write++
            }
        }

        return  write
    }

}

fun main() {
    val solution = RemoveZeroSolution()

// Test 1
    val nums1 = intArrayOf(0, 1, 0, 3, 12)
    solution.moveZeroes(nums1)
    println(nums1.contentToString())
// Expected: [1, 3, 12, 0, 0]
// Test 2
    val nums2 = intArrayOf(0)
    solution.moveZeroes(nums2)
    println(nums2.contentToString())
// Expected: [0]
// Test 3
    val nums3 = intArrayOf(1, 2, 3)
    solution.moveZeroes(nums3)
    println(nums3.contentToString())
// Expected: [1, 2, 3]
// Test 4
    val nums4 = intArrayOf(0, 0, 1)
    solution.moveZeroes(nums4)
    println(nums4.contentToString())
// Expected: [1, 0, 0]

}