package dsa.twopointer.questions.twoPointer

//Segregate 0s and 1s
//Difficulty: EasyAccuracy: 54.25%Submissions: 204K+Points: 2Average Time: 15m
//Given an array arr[] consisting of only 0's and 1's. Modify the array in-place to segregate 0s onto the left side and 1s onto the right side of the array.
//
//Examples :
//
//Input: arr[] = [0, 1, 0, 1, 0, 0, 1, 1, 1, 0]
//Output: [0, 0, 0, 0, 0, 1, 1, 1, 1, 1]
//Explanation:  After segregation, all the 0's are on the left and 1's are on the right. Modified array will be [0, 0, 0, 0, 0, 1, 1, 1, 1, 1].
//Input: arr[] = [1, 1]
//Output: [1, 1]
//Explanation: There are no 0s in the given array, so the modified array is [1, 1]
//Constraints:
//
//1 ≤ arr.size() ≤ 105
//0 ≤ arr[i] ≤ 1



class SegregateZerosAndOnes {

    fun segregate0and1(arr: IntArray) {
        var left = 0
        var right = arr.lastIndex

        while (left < right) {

            while (left < right && arr[left] == 0) {
                left++
            }

            while (left < right && arr[right] == 1) {
                right--
            }

            if (left < right) {
                val temp = arr[left]
                arr[left] = arr[right]
                arr[right] = temp

                left++
                right--
            }
        }
    }
}

fun main() {
    val solution = SegregateZerosAndOnes()

    val arr1 = intArrayOf(0, 1, 0, 1, 0, 0, 1, 1, 1, 0)
    solution.segregate0and1(arr1)
    println(arr1.contentToString())
    // [0, 0, 0, 0, 0, 1, 1, 1, 1, 1]

    val arr2 = intArrayOf(1, 1)
    solution.segregate0and1(arr2)
    println(arr2.contentToString())
    // [1, 1]

    val arr3 = intArrayOf(0, 0, 0, 0)
    solution.segregate0and1(arr3)
    println(arr3.contentToString())
    // [0, 0, 0, 0]

    val arr4 = intArrayOf(1, 0, 1, 0, 1, 0)
    solution.segregate0and1(arr4)
    println(arr4.contentToString())
    // [0, 0, 0, 1, 1, 1]
}