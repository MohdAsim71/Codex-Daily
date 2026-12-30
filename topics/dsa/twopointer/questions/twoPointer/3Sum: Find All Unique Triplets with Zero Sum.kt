package dsa.twopointer.questions.twoPointer

//3Sum: Find All Unique Triplets with Zero Sum
//Arrays
//Two Pointer
//931.2k views
//·
//14 min read
//Given an integer array nums, find all unique triplets [nums[i], nums[j], nums[k]] such that:
//i, j, and k are distinct indices.
//The sum of the three elements is equal to 0, i.e., nums[i] + nums[j] + nums[k] == 0.
//Return all such triplets without any duplicates.
//Example 1
//
//Input: nums = [-1, 0, 1, 2, -1, -4]
//
//Output: [[-1, -1, 2], [-1, 0, 1]]
//
//Explanation: The triplets [-1, -1, 2] and [-1, 0, 1] have a sum equal to 0. These are the only unique triplets that satisfy the condition.
//Example 2
//
//Input: nums = [0, 1, 1]
//
//Output: []
//
//Explanation: No triplet exists whose sum is equal to 0.
//Example 3
//
//Input: nums = [0, 0, 0]
//
//Output: [[0, 0, 0]]
//
//Explanation: The triplet [0, 0, 0] has a sum equal to 0.


class ThreeSumSolution2 {

    fun threeSum(nums: IntArray): List<List<Int>> {

        val result = mutableListOf<List<Int>>()

        nums.sort()

        for (i in nums.indices) {

            if (i > 0 && nums[i] == nums[i - 1]) continue

            var left = i + 1
            var right = nums.lastIndex

            while (left < right) {

                val sum = nums[i] + nums[left] + nums[right]

                when {

                    sum == 0 -> {

                        result.add(
                            listOf(nums[i], nums[left], nums[right])
                        )

                        val leftValue = nums[left]
                        val rightValue = nums[right]

                        while (left < right && nums[left] == leftValue) {
                            left++
                        }

                        while (left < right && nums[right] == rightValue) {
                            right--
                        }
                    }

                    sum < 0 -> left++

                    else -> right--
                }
            }
        }

        return result
    }
}

fun main() {

    val solution = ThreeSumSolution2()

    // Test 1
    val nums1 = intArrayOf(-1, 0, 1, 2, -1, -4)
    println(solution.threeSum(nums1))
    // Expected: [[-1, -1, 2], [-1, 0, 1]]

    // Test 2
    val nums2 = intArrayOf(0, 1, 1)
    println(solution.threeSum(nums2))
    // Expected: []

    // Test 3
    val nums3 = intArrayOf(0, 0, 0)
    println(solution.threeSum(nums3))
    // Expected: [[0, 0, 0]]

    // Test 4
    val nums4 = intArrayOf(-2, 0, 0, 2, 2)
    println(solution.threeSum(nums4))
    // Expected: [[-2, 0, 2]]

    // Test 5
    val nums5 = intArrayOf(-1, -1, -1, 2, 2, 2)
    println(solution.threeSum(nums5))
    // Expected: [[-1, -1, 2]]

    // Test 6
    val nums6 = intArrayOf(1, 2, 3, 4, 5)
    println(solution.threeSum(nums6))
    // Expected: []
}