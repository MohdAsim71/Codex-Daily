package dsa.twopointer.questions.twoPointer

//15. 3Sum
//Medium
//
//Topics
//premium lock icon
//Companies
//
//Hint
//Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
//
//Notice that the solution set must not contain duplicate triplets.
//
//
//
//Example 1:
//
//Input: nums = [-1,0,1,2,-1,-4]
//Output: [[-1,-1,2],[-1,0,1]]
//Explanation:
//nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
//nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
//nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
//The distinct triplets are [-1,0,1] and [-1,-1,2].
//Notice that the order of the output and the order of the triplets does not matter.
//Example 2:
//
//Input: nums = [0,1,1]
//Output: []
//Explanation: The only possible triplet does not sum up to 0.
//Example 3:
//
//Input: nums = [0,0,0]
//Output: [[0,0,0]]
//Explanation: The only possible triplet sums up to 0.
//
//
//Constraints:
//
//3 <= nums.length <= 3000
//-105 <= nums[i] <= 105

class ThreeSumSolution {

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

    val solution = ThreeSumSolution()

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
}