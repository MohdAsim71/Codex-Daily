package dsa.twopointer.questions.twoPointer

//5. Longest Palindromic Substring
//Medium
//
//Topics
//premium lock icon
//Companies
//
//Hint
//Given a string s, return the longest palindromic substring in s.
//
//
//
//Example 1:
//
//Input: s = "babad"
//Output: "bab"
//Explanation: "aba" is also a valid answer.
//Example 2:
//
//Input: s = "cbbd"
//Output: "bb"
//
//
//Constraints:
//
//1 <= s.length <= 1000
//s consist of only digits and English letters.



class LongestPalindromicSubstring {

    fun longestPalindrome(s: String): String {
        if (s.length < 2) return s

        var start = 0
        var maxLength = 0

        for (i in s.indices) {

            // Odd length palindrome
            var left = i
            var right = i

            while (left >= 0 && right < s.length && s[left] == s[right]) {
                if (right - left + 1 > maxLength) {
                    start = left
                    maxLength = right - left + 1
                }

                left--
                right++
            }

            // Even length palindrome
            left = i
            right = i + 1

            while (left >= 0 && right < s.length && s[left] == s[right]) {
                if (right - left + 1 > maxLength) {
                    start = left
                    maxLength = right - left + 1
                }

                left--
                right++
            }
        }

        return s.substring(start, start + maxLength)
    }
}

fun main() {
    val solution = LongestPalindromicSubstring()

    val s1 = "babad"
    println(solution.longestPalindrome(s1))
    // bab

    val s2 = "cbbd"
    println(solution.longestPalindrome(s2))
    // bb

    val s3 = "a"
    println(solution.longestPalindrome(s3))
    // a

    val s4 = "racecar"
    println(solution.longestPalindrome(s4))
    // racecar

    val s5 = "abba"
    println(solution.longestPalindrome(s5))
    // abba
}