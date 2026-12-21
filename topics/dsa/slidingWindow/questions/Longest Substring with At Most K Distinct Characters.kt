/*
Longest Substring with K Uniques
Difficulty: MediumAccuracy: 34.65%Submissions: 351K+Points: 4
You are given a string s consisting only lowercase alphabets and an integer k. Your task is to find the length of the longest substring that contains exactly k distinct characters.

Note : If no such substring exists, return -1.

Examples:

Input: s = "aabacbebebe", k = 3
Output: 7
Explanation: The longest substring with exactly 3 distinct characters is "cbebebe", which includes 'c', 'b', and 'e'.
Input: s = "aaaa", k = 2
Output: -1
Explanation: There's no substring with 2 distinct characters.
Input: s = "aabaaab", k = 2
Output: 7
Explanation: The entire string "aabaaab" has exactly 2 unique characters 'a' and 'b', making it the longest valid substring.
Constraints:

1 ≤ s.size() ≤ 105
1 ≤ k ≤ 26
Expected Complexities
Company Tags
Topic Tags
Related Articles*/

fun longestKSubstr(s: String, k: Int): Int {

    var left = 0
    var maxLength = -1
    var distinctCount = 0

    val frequency = IntArray(26)

    for (right in s.indices) {

        // 1. Add current character to the window
        val currentIndex = s[right] - 'a'

        if (frequency[currentIndex] == 0) {
            distinctCount++
        }

        frequency[currentIndex]++

        // 2. Shrink window if distinct characters exceed k
        while (distinctCount > k) {

            val leftIndex = s[left] - 'a'

            frequency[leftIndex]--

            if (frequency[leftIndex] == 0) {
                distinctCount--
            }

            left++
        }

        // 3. Update maximum length only when distinct count == k
        if (distinctCount == k) {
            maxLength = maxOf(maxLength, right - left + 1)
        }
    }

    return maxLength
}

fun main() {

    // Test 1
    println(longestKSubstr("aabacbebebe", 3)) // 7

    // Test 2
    println(longestKSubstr("aaaa", 2)) // -1

    // Test 3
    println(longestKSubstr("aabaaab", 2)) // 7
}
