package dsa.twopointer.questions.twoPointer

/*
 * LeetCode 167: Two Sum II - Input Array Is Sorted
 * Difficulty: Medium
 *
 * PROBLEM:
 * Given a 1-indexed array of integers sorted in non-decreasing order,
 * find two numbers whose sum equals the given target.
 *
 * Return the indices of these two numbers as an array [index1, index2].
 *
 * RULES:
 * 1. Indices must follow 1-based indexing.
 * 2. index1 must be smaller than index2.
 * 3. The same element cannot be used twice.
 * 4. Exactly one valid solution exists.
 * 5. Use only constant extra space (O(1)).
 *
 * EXAMPLES:
 *
 * Example 1:
 * Input:  numbers = [2, 7, 11, 15], target = 9
 * Output: [1, 2]
 * Explanation: 2 + 7 = 9
 *
 * Example 2:
 * Input:  numbers = [2, 3, 4], target = 6
 * Output: [1, 3]
 * Explanation: 2 + 4 = 6
 *
 * Example 3:
 * Input:  numbers = [-1, 0], target = -1
 * Output: [1, 2]
 * Explanation: -1 + 0 = -1
 *
 * CONSTRAINTS:
 * 2 <= numbers.length <= 30,000
 * -1000 <= numbers[i] <= 1000
 * -1000 <= target <= 1000
 * numbers is sorted in non-decreasing order.
 *
 * EXPECTED APPROACH:
 * Two Pointers
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */



private class TwoSumSolution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var left =0
        var right = numbers.size-1
        var sum = 0

        while (left<right)
        {
            sum = numbers[left]+numbers[right]
            if (sum==target)
            {
                return intArrayOf(left + 1, right + 1)
            } else if (sum < target)
            {
                left++
            } else {
                right--
            }
        }


        return intArrayOf()
    }
}

fun main() {
    val solution = TwoSumSolution()

    // Test 1
    println(solution.twoSum(intArrayOf(2, 7, 11, 15), 9).contentToString())
    // Expected: [1, 2]

    // Test 2
    println(solution.twoSum(intArrayOf(2, 3, 4), 6).contentToString())
    // Expected: [1, 3]

    // Test 3
    println(solution.twoSum(intArrayOf(-1, 0), -1).contentToString())
    // Expected: [1, 2]
}