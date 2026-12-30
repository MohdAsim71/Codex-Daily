package dsa.twopointer.questions.twoPointer

//18. 4Sum
//Medium
//
//Topics
//premium lock icon
//Companies
//Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:
//
//0 <= a, b, c, d < n
//a, b, c, and d are distinct.
//nums[a] + nums[b] + nums[c] + nums[d] == target
//You may return the answer in any order.
//
//
//
//Example 1:
//
//Input: nums = [1,0,-1,0,-2,2], target = 0
//Output: [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
//Example 2:
//
//Input: nums = [2,2,2,2,2], target = 8
//Output: [[2,2,2,2]]
//
//
//Constraints:
//
//1 <= nums.length <= 200
//-109 <= nums[i] <= 109
//-109 <= target <= 109

class FourSumSolution {

    fun fourSum(nums: IntArray, target: Int): List<List<Int>> {

        val result = mutableListOf<List<Int>>()

        nums.sort()

        for (i in 0 until nums.size - 3) {

            if (i > 0 && nums[i] == nums[i - 1]) continue

            for (j in i + 1 until nums.size - 2) {

                if (j > i + 1 && nums[j] == nums[j - 1]) continue

                var left = j + 1
                var right = nums.lastIndex

                while (left < right) {

                    val sum = nums[i].toLong() +
                            nums[j].toLong() +
                            nums[left].toLong() +
                            nums[right].toLong()

                    when {

                        sum == target.toLong() -> {

                            result.add(
                                listOf(
                                    nums[i],
                                    nums[j],
                                    nums[left],
                                    nums[right]
                                )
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

                        sum < target.toLong() -> left++

                        else -> right--
                    }
                }
            }
        }

        return result
    }
}

fun main() {

    val solution = FourSumSolution()

    // Test 1
    val nums1 = intArrayOf(1, 0, -1, 0, -2, 2)
    println(solution.fourSum(nums1, 0))
    // Expected: [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]

    // Test 2
    val nums2 = intArrayOf(2, 2, 2, 2, 2)
    println(solution.fourSum(nums2, 8))
    // Expected: [[2, 2, 2, 2]]

    // Test 3
    val nums3 = intArrayOf(0, 0, 0, 0)
    println(solution.fourSum(nums3, 0))
    // Expected: [[0, 0, 0, 0]]

    // Test 4
    val nums4 = intArrayOf(1, 2, 3, 4, 5)
    println(solution.fourSum(nums4, 100))
    // Expected: []

    // Test 5
    val nums5 = intArrayOf(-3, -1, 0, 2, 4, 5)
    println(solution.fourSum(nums5, 2))
    // Expected: [[-3, -1, 2, 4]]

    // Test 6 - Large numbers
    val nums6 = intArrayOf(1000000000, 1000000000, -1000000000, -1000000000)
    println(solution.fourSum(nums6, 0))
    // Expected: [[-1000000000, -1000000000, 1000000000, 1000000000]]
}