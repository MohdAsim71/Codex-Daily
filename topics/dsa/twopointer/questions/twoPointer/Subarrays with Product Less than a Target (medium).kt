package dsa.twopointer.questions.twoPointer
//
//713. Subarray Product Less Than K
//Medium
//
//Topics
//premium lock icon
//Companies
//
//Hint
//You are given an array of integers nums and an integer k.
//
//Return the number of contiguous subarrays where the product of all the elements in the subarray is strictly less than k.
//
//
//
//Example 1:
//
//Input: nums = [10,5,2,6], k = 100
//Output: 8
//Explanation: The 8 subarrays that have product less than 100 are:
//[10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
//Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
//Example 2:
//
//Input: nums = [1,2,3], k = 0
//Output: 0
//
//
//Constraints:
//
//1 <= nums.length <= 3 * 104
//1 <= nums[i] <= 1000
//0 <= k <= 106


class SubarrayProductLessThanK {

    fun numSubarrayProductLessThanK(nums: IntArray, k: Int): Int {
        if (k <= 1) return 0

        var left = 0
        var product = 1
        var count = 0

        for (right in nums.indices) {
            product *= nums[right]

            while (product >= k) {
                product /= nums[left]
                left++
            }

            count += right - left + 1
        }

        return count
    }
}

fun main() {
    val solution = SubarrayProductLessThanK()

    val nums1 = intArrayOf(10, 5, 2, 6)
    println(solution.numSubarrayProductLessThanK(nums1, 100))
    // 8

    val nums2 = intArrayOf(1, 2, 3)
    println(solution.numSubarrayProductLessThanK(nums2, 0))
    // 0

    val nums3 = intArrayOf(1, 2, 3)
    println(solution.numSubarrayProductLessThanK(nums3, 5))
    // 4

    val nums4 = intArrayOf(1, 1, 1)
    println(solution.numSubarrayProductLessThanK(nums4, 2))
    // 6
}