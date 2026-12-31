package dsa.twopointer.questions.twoPointer

//Given an array, find the length of the smallest subarray in it which when sorted will sort the whole array.
//
//Example 1:
//
//Input: [1, 2, 5, 3, 7, 10, 9, 12]
//Output: 5
//Explanation: We need to sort only the subarray [5, 3, 7, 10, 9] to make the whole array sorted
//Example 2:
//
//Input: [1, 3, 2, 0, -1, 7, 10]
//Output: 5
//Explanation: We need to sort only the subarray [1, 3, 2, 0, -1] to make the whole array sorted
//Example 3:
//
//Input: [1, 2, 3]
//Output: 0
//Explanation: The array is already sorted
//Example 4:
//
//Input: [3, 2, 1]
//Output: 3


class ShortestUnsortedContinuousSubarray {

    fun findUnsortedSubarray(nums: IntArray): Int {
        var left = 0
        var right = nums.lastIndex

        // Find the first element that is out of order from the left
        while (left < nums.lastIndex && nums[left] <= nums[left + 1]) {
            left++
        }

        // Array is already sorted
        if (left == nums.lastIndex) return 0

        // Find the first element that is out of order from the right
        while (right > 0 && nums[right] >= nums[right - 1]) {
            right--
        }

        // Find minimum and maximum inside the unsorted subarray
        var min = nums[left]
        var max = nums[left]

        for (i in left..right) {
            min = minOf(min, nums[i])
            max = maxOf(max, nums[i])
        }

        // Expand left boundary if needed
        while (left > 0 && nums[left - 1] > min) {
            left--
        }

        // Expand right boundary if needed
        while (right < nums.lastIndex && nums[right + 1] < max) {
            right++
        }

        return right - left + 1
    }
}

fun main() {
    val solution = ShortestUnsortedContinuousSubarray()

    val nums1 = intArrayOf(1, 2, 5, 3, 7, 10, 9, 12)
    println(solution.findUnsortedSubarray(nums1))
    // 5

    val nums2 = intArrayOf(1, 3, 2, 0, -1, 7, 10)
    println(solution.findUnsortedSubarray(nums2))
    // 5

    val nums3 = intArrayOf(1, 2, 3)
    println(solution.findUnsortedSubarray(nums3))
    // 0

    val nums4 = intArrayOf(3, 2, 1)
    println(solution.findUnsortedSubarray(nums4))
    // 3
}