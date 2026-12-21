/*
1004. Max Consecutive Ones III
Medium

Topics
premium lock icon
Companies

Hint
Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.



Example 1:

Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
Example 2:

Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.


Constraints:

1 <= nums.length <= 105
nums[i] is either 0 or 1.
0 <= k <= nums.length*/


fun longestOnes(nums: IntArray, k: Int): Int {

    var left = 0
    var maxLength = 0
    var zeroCount = 0

    for (right in nums.indices) {

        // 1. Count zeros in the current window
        if (nums[right] == 0) {
            zeroCount++
        }

        // 2. Shrink window if zeros exceed k
        while (zeroCount > k) {

            if (nums[left] == 0) {
                zeroCount--
            }

            left++
        }

        // 3. Update maximum window length
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}

fun main() {

    // Test 1
    println(
        longestOnes(
            intArrayOf(1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0),
            2
        )
    ) // 6

    // Test 2
    println(
        longestOnes(
            intArrayOf(0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1),
            3
        )
    ) // 10

    // Test 3
    println(
        longestOnes(
            intArrayOf(1, 1, 1, 1, 1),
            0
        )
    ) // 5

    // Test 4
    println(
        longestOnes(
            intArrayOf(0, 0, 0, 0),
            2
        )
    ) // 2
}
