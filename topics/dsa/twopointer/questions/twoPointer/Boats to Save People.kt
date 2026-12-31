package dsa.twopointer.questions.twoPointer

//881. Boats to Save People
//Medium
//
//Topics
//premium lock icon
//Companies
//You are given an array people where people[i] is the weight of the ith person, and an infinite number of boats where each boat can carry a maximum weight of limit.
// Each boat carries at most two people at the same time, provided the sum of the weight of those people is at most limit.
//
//Return the minimum number of boats to carry every given person.
//
//
//
//Example 1:
//
//Input: people = [1,2], limit = 3
//Output: 1
//Explanation: 1 boat (1, 2)
//Example 2:
//
//Input: people = [3,2,2,1], limit = 3
//Output: 3
//Explanation: 3 boats (1, 2), (2) and (3)
//Example 3:
//
//Input: people = [3,5,3,4], limit = 5
//Output: 4
//Explanation: 4 boats (3), (3), (4), (5)
//
//
//Constraints:
//
//1 <= people.length <= 5 * 104
//1 <= people[i] <= limit <= 3 * 104

class BoatsToSavePeopleSolution {

    fun numRescueBoats(people: IntArray, limit: Int): Int {

        people.sort()

        var left = 0
        var right = people.lastIndex

        var boats = 0

        while (left <= right) {

            if (people[left] + people[right] <= limit) {
                left++
            }

            right--

            boats++
        }

        return boats
    }
}

fun main() {

    val solution = BoatsToSavePeopleSolution()

    // Test 1
    val people1 = intArrayOf(1, 2)
    println(solution.numRescueBoats(people1, 3))
    // Expected: 1

    // Test 2
    val people2 = intArrayOf(3, 2, 2, 1)
    println(solution.numRescueBoats(people2, 3))
    // Expected: 3

    // Test 3
    val people3 = intArrayOf(3, 5, 3, 4)
    println(solution.numRescueBoats(people3, 5))
    // Expected: 4

    // Test 4
    val people4 = intArrayOf(1, 1, 1, 1)
    println(solution.numRescueBoats(people4, 2))
    // Expected: 2

    // Test 5
    val people5 = intArrayOf(5, 5, 5, 5)
    println(solution.numRescueBoats(people5, 5))
    // Expected: 4

    // Test 6
    val people6 = intArrayOf(2, 2, 2, 2)
    println(solution.numRescueBoats(people6, 4))
    // Expected: 2
}