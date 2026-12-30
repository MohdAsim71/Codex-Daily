package dsa.twopointer.questions.twoPointer

//11. Container With Most Water
//Medium
//
//Topics
//premium lock icon
//Companies
//
//Hint
//You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]).
//
//Find two lines that together with the x-axis form a container, such that the container contains the most water.
//
//Return the maximum amount of water a container can store.
//
//Notice that you may not slant the container.
//
//
//
//Example 1:
//
//
//Input: height = [1,8,6,2,5,4,8,3,7]
//Output: 49
//Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
//Example 2:
//
//Input: height = [1,1]
//Output: 1
//
//
//Constraints:
//
//n == height.length
//2 <= n <= 105
//0 <= height[i] <= 104

private class ContainerWithMostWaterSolution {

    fun maxArea(height: IntArray): Int {
        var left = 0
        var right = height.size - 1

        var maxArea = 0

        while (left < right) {

            val width = right - left
            val minHeight = minOf(height[left], height[right])

            val area = width * minHeight

            maxArea = maxOf(maxArea, area)

            if (height[left] < height[right]) {
                left++
            } else {
                right--
            }
        }

        return maxArea
    }
}

fun main() {
    val solution = ContainerWithMostWaterSolution()

    // Test 1
    println(solution.maxArea(intArrayOf(1, 8, 6, 2, 5, 4, 8, 3, 7)))
    // Expected: 49

    // Test 2
    println(solution.maxArea(intArrayOf(1, 1)))
    // Expected: 1

    // Test 3
    println(solution.maxArea(intArrayOf(4, 3, 2, 1, 4)))
    // Expected: 16

    // Test 4
    println(solution.maxArea(intArrayOf(1, 2, 1)))
    // Expected: 2
}