package dsa.twopointer.questions.twoPointer

//360. 3Sum Smaller
//
//Given an array of n integers nums and an integer target.
//
//Find the number of index triplets i, j, k with 0 <= i < j < k < n that satisfy the condition nums[i] + nums[j] + nums[k] < target.
//Example 1:
//
//Input: nums = [-2,0,1,3], target = 2
//
//Output: 2
//
//Explanation:
//
//Because there are two triplets which sums are less than 2:
//
//[-2,0,1]
//
//[-2,0,3]
//Example 2:
//
//Input: nums = [0], target = 0
//
//Output: 0
//
//Explanation:
//
//The array have only one element, so no valid triplets exist.
//Now Your Turn!
//Pick the correct output for the given input
//Input: nums = [1, 2, 3, 4, 5], target = 8
//
//1
//
//5
//
//3
//
//2
//Still unsure what the problem is asking ?
//Let’s go through a few more examples, step by step, to make it clearer.
//Constraints:
//
//n == nums.length
//0 <= n <= 3500
//-100 <= nums[i] <= 100
//-100 <= target <= 100
//Advertisements
//
//Hints
//
//Hint 1
//Hint 2
//Frequently Occurring Doubts
//
//Can we solve this problem using binary search?
//Why does sorting the array help in the two-pointer approach?
//Interview Follow-up Questions
//
//How would this problem change if the condition was <= target instead of < target?
//How can we solve this problem if nums contains negative numbers?
//Fun Facts
//
//Fun Fact 1
//Fun Fact 2

class ThreeSumSmallerSolution {

    fun threeSumSmaller(nums: IntArray, target: Int): Int {

        nums.sort()

        var count = 0

        for (i in 0 until nums.size - 2) {

            var left = i + 1
            var right = nums.lastIndex

            while (left < right) {

                val sum = nums[i] + nums[left] + nums[right]

                if (sum < target) {

                    count += right - left

                    left++

                } else {

                    right--
                }
            }
        }

        return count
    }
}

fun main() {

    val solution = ThreeSumSmallerSolution()

    // Test 1
    val nums1 = intArrayOf(-2, 0, 1, 3)
    println(solution.threeSumSmaller(nums1, 2))
    // Expected: 2

    // Test 2
    val nums2 = intArrayOf(0)
    println(solution.threeSumSmaller(nums2, 0))
    // Expected: 0

    // Test 3
    val nums3 = intArrayOf(1, 2, 3, 4, 5)
    println(solution.threeSumSmaller(nums3, 8))
    // Expected: 2

    // Test 4
    val nums4 = intArrayOf(0, 0, 0, 0)
    println(solution.threeSumSmaller(nums4, 1))
    // Expected: 4

    // Test 5
    val nums5 = intArrayOf(-1, -1, -1, -1)
    println(solution.threeSumSmaller(nums5, 0))
    // Expected: 4

}