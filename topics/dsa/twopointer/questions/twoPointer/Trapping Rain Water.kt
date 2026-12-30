package dsa.twopointer.questions.twoPointer

//42. Trapping Rain Water
//Hard
//
//Topics
//premium lock icon
//Companies
//Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.
//
//
//
//Example 1:
//
//
//Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
//Output: 6
//Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.
//Example 2:
//
//Input: height = [4,2,0,3,2,5]
//Output: 9
//
//
//Constraints:
//
//n == height.length
//1 <= n <= 2 * 104
//0 <= height[i] <= 105

private class TrappingRainWaterSolution {

    fun trap(height: IntArray): Int {
        var left = 0
        var right = height.size - 1

        var leftMax = 0
        var rightMax = 0

        var water = 0

        while (left < right) {

            if (height[left] < height[right]) {

                if (height[left] >= leftMax) {
                    leftMax = height[left]
                } else {
                    water += leftMax - height[left]
                }

                left++

            } else {

                if (height[right] >= rightMax) {
                    rightMax = height[right]
                } else {
                    water += rightMax - height[right]
                }

                right--
            }
        }

        return water
    }
}

fun main() {
    val solution = TrappingRainWaterSolution()

    // Test 1
    println(solution.trap(intArrayOf(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1)))
    // Expected: 6

    // Test 2
    println(solution.trap(intArrayOf(4, 2, 0, 3, 2, 5)))
    // Expected: 9

    // Test 3
    println(solution.trap(intArrayOf(1, 0, 1)))
    // Expected: 1

    // Test 4
    println(solution.trap(intArrayOf(3, 0, 2, 0, 4)))
    // Expected: 7
}