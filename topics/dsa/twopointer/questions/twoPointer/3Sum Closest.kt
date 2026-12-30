package dsa.twopointer.questions.twoPointer

import kotlin.math.abs

//You are given an integer array nums of length n and an integer target.
//
//Find three integers at distinct indices in nums such that the sum is closest to target.
//
//Return the sum of the three integers.
//
//You may assume that each input would have exactly one solution.
//
//
//
//Example 1:
//
//Input: nums = [-1,2,1,-4], target = 1
//Output: 2
//Explanation: The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).
//Example 2:
//
//Input: nums = [0,0,0], target = 1
//Output: 0
//Explanation: The sum that is closest to the target is 0. (0 + 0 + 0 = 0).
//
//
//Constraints:
//
//3 <= nums.length <= 500
//-1000 <= nums[i] <= 1000
//-104 <= target <= 104

class ThreeSumClosestSolution {

    fun threeSumClosest(nums: IntArray, target: Int): Int {

        nums.sort()

        var closestSum = nums[0] + nums[1] + nums[2]

        for (i in 0 until nums.size - 2) {

            var left = i + 1
            var right = nums.lastIndex

            while (left < right) {

                val sum = nums[i] + nums[left] + nums[right]

                if (abs(sum - target) <
                    abs(closestSum - target)
                ) {
                    closestSum = sum
                }

                when {
                    sum == target -> return sum

                    sum < target -> left++

                    else -> right--
                }
            }
        }

        return closestSum
    }
}

fun main() {

    val solution = ThreeSumClosestSolution()

    // Test 1
    val nums1 = intArrayOf(-1, 2, 1, -4)
    println(solution.threeSumClosest(nums1, 1))
    // Expected: 2

    // Test 2
    val nums2 = intArrayOf(0, 0, 0)
    println(solution.threeSumClosest(nums2, 1))
    // Expected: 0

    // Test 3
    val nums3 = intArrayOf(1, 1, 1, 0)
    println(solution.threeSumClosest(nums3, -100)
    )
    // Expected: 2

    // Test 4
    val nums4 = intArrayOf(1, 2, 4, 8, 16, 32, 64, 128)
    println(solution.threeSumClosest(nums4, 82))
    // Expected: 82
}