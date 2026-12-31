package dsa.twopointer.questions.twoPointer

//977. Squares of a Sorted Array
//Easy
//
//Topics
//premium lock icon
//Companies
//Given an integer array nums sorted in non-decreasing order, return an array of the squares of each number sorted in non-decreasing order.
//
//
//
//Example 1:
//
//Input: nums = [-4,-1,0,3,10]
//Output: [0,1,9,16,100]
//Explanation: After squaring, the array becomes [16,1,0,9,100].
//After sorting, it becomes [0,1,9,16,100].
//Example 2:
//
//Input: nums = [-7,-3,2,3,11]
//Output: [4,9,9,49,121]
//
//
//Constraints:
//
//1 <= nums.length <= 104
//-104 <= nums[i] <= 104
//nums is sorted in non-decreasing order.

class SquaresOfSortedArray {

    fun sortedSquares(nums: IntArray): IntArray {
        val result = IntArray(nums.size)

        var left = 0
        var right = nums.lastIndex
        var index = nums.lastIndex

        while (left <= right) {
            val leftSquare = nums[left] * nums[left]
            val rightSquare = nums[right] * nums[right]

            if (leftSquare > rightSquare) {
                result[index] = leftSquare
                left++
            } else {
                result[index] = rightSquare
                right--
            }

            index--
        }

        return result
    }
}

fun main() {
    val solution = SquaresOfSortedArray()

    val nums1 = intArrayOf(-4, -1, 0, 3, 10)
    println(solution.sortedSquares(nums1).contentToString())
    // [0, 1, 9, 16, 100]

    val nums2 = intArrayOf(-7, -3, 2, 3, 11)
    println(solution.sortedSquares(nums2).contentToString())
    // [4, 9, 9, 49, 121]

    val nums3 = intArrayOf(-5, -3, -1)
    println(solution.sortedSquares(nums3).contentToString())
    // [1, 9, 25]

    val nums4 = intArrayOf(1, 2, 3, 4)
    println(solution.sortedSquares(nums4).contentToString())
    // [1, 4, 9, 16]
}