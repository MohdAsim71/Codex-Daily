/*


Code

Testcase

Test Result
Test Result
438. Find All Anagrams in a String
Medium

Topics
premium lock icon
Companies
Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return the answer in any order.



Example 1:

Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".
Example 2:

Input: s = "abab", p = "ab"
Output: [0,1,2]
Explanation:
The substring with start index = 0 is "ab", which is an anagram of "ab".
The substring with start index = 1 is "ba", which is an anagram of "ab".
The substring with start index = 2 is "ab", which is an anagram of "ab".


Constraints:

1 <= s.length, p.length <= 3 * 104
s and p consist of lowercase English letters.*/


fun findAnagrams(s: String, p: String): List<Int> {

    val result = mutableListOf<Int>()

    if (p.length > s.length) return result

    val pFrequency = IntArray(26)
    val windowFrequency = IntArray(26)

    // 1. Store frequency of characters in p
    for (char in p) {
        pFrequency[char - 'a']++
    }

    var left = 0

    // 2. Traverse string s
    for (right in s.indices) {

        // Add current character
        windowFrequency[s[right] - 'a']++

        // 3. Maintain fixed window size equal to p.length
        if (right - left + 1 > p.length) {

            windowFrequency[s[left] - 'a']--
            left++
        }

        // 4. Compare character frequencies
        if (windowFrequency.contentEquals(pFrequency)) {
            result.add(left)
        }
    }

    return result
}


fun main() {

    // Test 1
    println(findAnagrams("cbaebabacd", "abc"))
    // Output: [0, 6]

    // Test 2
    println(findAnagrams("abab", "ab"))
    // Output: [0, 1, 2]

    // Test 3
    println(findAnagrams("aaaa", "aa"))
    // Output: [0, 1, 2]

    // Test 4
    println(findAnagrams("abc", "abcd"))
    // Output: []

    // Test 5
    println(findAnagrams("baa", "aa"))
    // Output: [1]
}
