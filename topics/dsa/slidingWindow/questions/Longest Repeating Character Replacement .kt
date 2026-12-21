/*
424. Longest Repeating Character Replacement
Medium

Topics
premium lock icon
Companies
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

Return the length of the longest substring containing the same letter you can get after performing the above operations.



Example 1:

Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.
Example 2:

Input: s = "AABABBA", k = 1
Output: 4
Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
The substring "BBBB" has the longest repeating letters, which is 4.
There may exists other ways to achieve this answer too.


Constraints:

1 <= s.length <= 105
s consists of only uppercase English letters.
0 <= k <= s.length*/


fun characterReplacement(s: String, k: Int): Int {

    var left = 0
    var maxLength = 0
    var maxFrequency = 0

    val frequency = IntArray(26)

    for (right in s.indices) {

        // 1. Add current character to the window
        val currentIndex = s[right] - 'A'

        frequency[currentIndex]++

        // 2. Track the maximum frequency of any character
        maxFrequency = maxOf(maxFrequency, frequency[currentIndex])

        // 3. Calculate characters that need replacement
        val windowLength = right - left + 1

        // 4. Shrink window if replacements exceed k
        if (windowLength - maxFrequency > k) {

            val leftIndex = s[left] - 'A'

            frequency[leftIndex]--

            left++
        }

        // 5. Update maximum window length
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}

fun main() {

    // Test 1
    println(characterReplacement("ABAB", 2)) // 4

    // Test 2
    println(characterReplacement("AABABBA", 1)) // 4

    // Test 3
    println(characterReplacement("AAAA", 2)) // 4

    // Test 4
    println(characterReplacement("ABCDE", 1)) // 2

    // Test 5
    println(characterReplacement("ABAA", 0)) // 2
}
