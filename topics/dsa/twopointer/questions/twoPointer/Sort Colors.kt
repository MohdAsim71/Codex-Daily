package dsa.twopointer.questions.twoPointer

//75. Sort Colors
//Medium
//
//Topics
//premium lock icon
//Companies
//
//Hint
//You are given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.
//
//We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.
//
//You must solve this problem without using the library's sort function.
//
//
//
//Example 1:
//
//Input: nums = [2,0,2,1,1,0]
//
//Output: [0,0,1,1,2,2]
//
//Explanation:
//
//The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.
//
//Example 2:
//
//Input: nums = [2,0,1]
//
//Output: [0,1,2]
//
//Explanation:
//
//The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.
//
//
//
//Constraints:
//
//n == nums.length
//1 <= n <= 300
//nums[i] is either 0, 1, or 2.
//
//
//Follow up: Could you come up with a one-pass algorithm using only constant extra space?



class SortColors {

    fun sortColors(nums: IntArray) {
        var low = 0
        var mid = 0
        var high = nums.lastIndex

        while (mid <= high) {
            when (nums[mid]) {
                0 -> {
                    val temp = nums[low]
                    nums[low] = nums[mid]
                    nums[mid] = temp

                    low++
                    mid++
                }

                1 -> {
                    mid++
                }

                2 -> {
                    val temp = nums[mid]
                    nums[mid] = nums[high]
                    nums[high] = temp

                    high--
                }
            }
        }
    }
}

fun main() {
    val solution = SortColors()

    val nums1 = intArrayOf(2, 0, 2, 1, 1, 0)
    solution.sortColors(nums1)
    println(nums1.contentToString())
    // [0, 0, 1, 1, 2, 2]

    val nums2 = intArrayOf(2, 0, 1)
    solution.sortColors(nums2)
    println(nums2.contentToString())
    // [0, 1, 2]

    val nums3 = intArrayOf(0, 0, 1, 1, 2, 2)
    solution.sortColors(nums3)
    println(nums3.contentToString())
    // [0, 0, 1, 1, 2, 2]

    val nums4 = intArrayOf(2, 2, 1, 0, 0, 1)
    solution.sortColors(nums4)
    println(nums4.contentToString())
    // [0, 0, 1, 1, 2, 2]
}