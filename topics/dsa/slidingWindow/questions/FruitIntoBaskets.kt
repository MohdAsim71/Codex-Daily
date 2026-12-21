package dsa.slidingWindow.questions

/*
904. Fruit Into Baskets
Medium

Topics
premium lock icon
Companies
You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are represented by an integer array fruits where fruits[i] is the type of fruit the ith tree produces.

You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:

You only have two baskets, and each basket can only hold a single type of fruit. There is no limit on the amount of fruit each basket can hold.
Starting from any tree of your choice, you must pick exactly one fruit from every tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
Once you reach a tree with fruit that cannot fit in your baskets, you must stop.
Given the integer array fruits, return the maximum number of fruits you can pick.



Example 1:

Input: fruits = [1,2,1]
Output: 3
Explanation: We can pick from all 3 trees.
Example 2:

Input: fruits = [0,1,2,2]
Output: 3
Explanation: We can pick from trees [1,2,2].
If we had started at the first tree, we would only pick from trees [0,1].
Example 3:

Input: fruits = [1,2,3,2,2]
Output: 4
Explanation: We can pick from trees [2,3,2,2].
If we had started at the first tree, we would only pick from trees [1,2].


Constraints:

1 <= fruits.length <= 105
0 <= fruits[i] < fruits.length*/

fun totalFruit(fruits: IntArray): Int {

    var left = 0
    var maxLength = 0

    val fruitCount = HashMap<Int, Int>()

    for (right in fruits.indices) {

        // 1. Expand window: Add current fruit
        val fruit = fruits[right]
        fruitCount[fruit] = fruitCount.getOrDefault(fruit, 0) + 1

        // 2. Shrink window while we have more than 2 fruit types
        while (fruitCount.size > 2) {

            val leftFruit = fruits[left]

            // Remove left fruit from frequency map
            fruitCount[leftFruit] = fruitCount[leftFruit]!! - 1

            // Remove fruit type if its count becomes zero
            if (fruitCount[leftFruit] == 0) {
                fruitCount.remove(leftFruit)
            }

            left++
        }

        // 3. Update maximum window length
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}


// ─── Main ─────────────────────────────────────────────────────────────

fun main() {

    // Test 1 → expected: 3 ([1,2,1])
    println("Test 1: ${totalFruit(intArrayOf(1, 2, 1))}")

    // Test 2 → expected: 3 ([1,2,2])
    println("Test 2: ${totalFruit(intArrayOf(0, 1, 2, 2))}")

    // Test 3 → expected: 4 ([2,3,2,2])
    println("Test 3: ${totalFruit(intArrayOf(1, 2, 3, 2, 2))}")

    // Test 4 → expected: 5 ([1,1,1,1,1])
    println("Test 4: ${totalFruit(intArrayOf(1, 1, 1, 1, 1))}")

    // Test 5 → expected: 4 ([1,2,1,2])
    println("Test 5: ${totalFruit(intArrayOf(1, 2, 1, 2, 3))}")
}
