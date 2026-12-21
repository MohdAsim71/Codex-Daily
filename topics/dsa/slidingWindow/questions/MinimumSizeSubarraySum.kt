/*
209. Minimum Size Subarray Sum
Medium

Topics
premium lock icon
Companies
Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.



Example 1:

Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.
Example 2:

Input: target = 4, nums = [1,4,4]
Output: 1
Example 3:

Input: target = 11, nums = [1,1,1,1,1,1,1,1]
Output: 0


Constraints:

1 <= target <= 109
1 <= nums.length <= 105
1 <= nums[i] <= 104


Follow up: If you have figured out the O(n) solution, try coding another solution of which the time complexity is O(n log(n)).*/



fun minSubArrayLen(target: Int, nums: IntArray): Int {
    var left = 0
    var windowSum = 0
    var minLength = Int.MAX_VALUE

    for (right in nums.indices) {

        // 1. Expand window
        windowSum += nums[right]

        // 2. Shrink window while condition is satisfied
        while (windowSum >= target) {

            // 3. Update minimum length
            minLength = minOf(minLength, right - left + 1)

            // 4. Remove left element
            windowSum -= nums[left]
            left++
        }
    }

    return if (minLength == Int.MAX_VALUE) 0 else minLength
}

// ─── Main ─────────────────────────────────────────────────────────────────────
fun main() {

    // Test 1 → expected: 2 ([4,3])
    println("Test 1: ${minSubArrayLen(7, intArrayOf(2, 3, 1, 2, 4, 3))}")

    // Test 2 → expected: 1 ([4])
    println("Test 2: ${minSubArrayLen(4, intArrayOf(1, 4, 4))}")

    // Test 3 → expected: 0 (No valid subarray)
    println("Test 3: ${minSubArrayLen(11, intArrayOf(1, 1, 1, 1, 1, 1, 1, 1))}")

    // Test 4 → expected: 3 ([1,2,3])
    println("Test 4: ${minSubArrayLen(6, intArrayOf(1, 2, 3, 4, 5))}")

    // Test 5 → expected: 1 ([10])
    println("Test 5: ${minSubArrayLen(7, intArrayOf(10, 2, 3))}")
}
