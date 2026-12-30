package dsa.twopointer.questions.twoPointer

//You are looking for Two Sum with Unique Pairs — where duplicate numbers should not produce duplicate pairs.
//
//Problem: Two Sum – Unique Pairs
//
//Difficulty: Easy
//Topics: Array, HashSet, Two Pointers
//
//Problem Statement
//
//Given an integer array nums and an integer target, find all unique pairs of numbers whose sum equals the target.
//
//* Each pair should contain two different elements.
//* Duplicate pairs are not allowed.
//* Return only unique pairs, regardless of how many times the numbers appear in the array.
//
//Example 1
//
//Input:
//
//nums = [1, 1, 1, 2, 2, 3, 3, 3]
//target = 4
//
//Output:
//
//[[1, 3], [2, 2]]
//
//Explanation:
//
//* 1 + 3 = 4
//* 2 + 2 = 4
//
//Even though 1 and 3 appear multiple times, we return their pair only once.
//
//Example 2
//
//Input:
//
//nums = [1, 2, 2, 3, 4, 4, 5]
//target = 6
//
//Output:
//
//[[1, 5], [2, 4]]
//
//⸻


class TwoSumUniqueSolution {

    fun twoSumUnique(nums: IntArray, target: Int): List<List<Int>> {

        val result = mutableListOf<List<Int>>()

        val sortedNums = nums.sorted()

        var left = 0
        var right = sortedNums.lastIndex

        while (left < right) {

            val sum = sortedNums[left] + sortedNums[right]

            when {
                sum == target -> {

                    result.add(
                        listOf(sortedNums[left], sortedNums[right])
                    )

                    val leftValue = sortedNums[left]
                    val rightValue = sortedNums[right]

                    // Skip duplicate values
                    while (left < right && sortedNums[left] == leftValue) {
                        left++
                    }

                    while (left < right && sortedNums[right] == rightValue) {
                        right--
                    }
                }

                sum < target -> left++

                else -> right--
            }
        }

        return result
    }
}

fun main() {

    val solution = TwoSumUniqueSolution()

    // Test 1
    val nums1 = intArrayOf(1, 1, 1, 2, 2, 3, 3, 3)
    println(solution.twoSumUnique(nums1, 4))
    // Expected: [[1, 3], [2, 2]]

    // Test 2
    val nums2 = intArrayOf(1, 2, 2, 3, 4, 4, 5)
    println(solution.twoSumUnique(nums2, 6))
    // Expected: [[1, 5], [2, 4]]

    // Test 3
    val nums3 = intArrayOf(1, 1, 1, 1)
    println(solution.twoSumUnique(nums3, 2))
    // Expected: [[1, 1]]

    // Test 4
    val nums4 = intArrayOf(1, 2, 3, 4, 5)
    println(solution.twoSumUnique(nums4, 10))
    // Expected: []

    // Test 5
    val nums5 = intArrayOf(-2, -1, 0, 1, 2, 3)
    println(solution.twoSumUnique(nums5, 1))
    // Expected: [[-2, 3], [-1, 2], [0, 1]]
}
