/*
567. Permutation in String
Medium

Topics
premium lock icon
Companies

Hint
Given two strings s1 and s2, return true if s2 contains a permutation of s1, or false otherwise.

In other words, return true if one of s1's permutations is the substring of s2.



Example 1:

Input: s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: s2 contains one permutation of s1 ("ba").
Example 2:

Input: s1 = "ab", s2 = "eidboaoo"
Output: false


Constraints:

1 <= s1.length, s2.length <= 104
s1 and s2 consist of lowercase English letters.*/


fun checkInclusion(s1: String, s2: String): Boolean {

    if (s1.length > s2.length) return false

    val s1Frequency = IntArray(26)
    val windowFrequency = IntArray(26)

    // 1. Store frequency of characters in s1
    for (char in s1) {
        s1Frequency[char - 'a']++
    }

    var left = 0

    // 2. Sliding window over s2
    for (right in s2.indices) {

        // Add current character
        windowFrequency[s2[right] - 'a']++

        // 3. Maintain window size equal to s1 length
        if (right - left + 1 > s1.length) {

            windowFrequency[s2[left] - 'a']--
            left++
        }

        // 4. Compare character frequencies
        if (windowFrequency.contentEquals(s1Frequency)) {
            return true
        }
    }

    return false
}

fun main() {

    // Test 1
    println(checkInclusion("ab", "eidbaooo")) // true

    // Test 2
    println(checkInclusion("ab", "eidboaoo")) // false

    // Test 3
    println(checkInclusion("abc", "bbbca")) // true

    // Test 4
    println(checkInclusion("a", "ab")) // true

    // Test 5
    println(checkInclusion("abc", "cba")) // true
}
