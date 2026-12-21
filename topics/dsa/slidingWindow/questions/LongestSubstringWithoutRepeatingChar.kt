/*
3. Longest Substring Without Repeating Characters
Medium

Topics
premium lock icon
Companies

Hint
Given a string s, find the length of the longest substring without duplicate characters.



Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.


Constraints:

0 <= s.length <= 105
s consists of English letters, digits, symbols and spaces.*/


fun lengthOfLongestSubstring(s: String): Int {

    var left = 0
    var maxLength = 0

    val charSet = HashSet<Char>()

    for (right in s.indices) {

        // 1. Shrink window while duplicate character exists
        while (s[right] in charSet) {

            charSet.remove(s[left])
            left++
        }

        // 2. Expand window: Add current character
        charSet.add(s[right])

        // 3. Update maximum window length
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}


// ─── Main ─────────────────────────────────────────────────────────────

fun main() {

    // Test 1 → expected: 3 ("abc")
    println("Test 1: ${lengthOfLongestSubstring("abcabcbb")}")

    // Test 2 → expected: 1 ("b")
    println("Test 2: ${lengthOfLongestSubstring("bbbbb")}")

    // Test 3 → expected: 3 ("wke")
    println("Test 3: ${lengthOfLongestSubstring("pwwkew")}")

    // Test 4 → expected: 0 (Empty string)
    println("Test 4: ${lengthOfLongestSubstring("")}")

    // Test 5 → expected: 5 ("abcde")
    println("Test 5: ${lengthOfLongestSubstring("abcde")}")
}
