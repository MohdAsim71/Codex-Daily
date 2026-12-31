package dsa.twopointer.questions.twoPointer

//392. Is Subsequence
//Easy
//
//Topics
//premium lock icon
//Companies
//Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
//
//A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).
//
//
//
//Example 1:
//
//Input: s = "abc", t = "ahbgdc"
//Output: true
//Example 2:
//
//Input: s = "axc", t = "ahbgdc"
//Output: false
//
//
//Constraints:
//
//0 <= s.length <= 100
//0 <= t.length <= 104
//s and t consist only of lowercase English letters.
//
//
//Follow up: Suppose there are lots of incoming s, say s1, s2, ..., sk where k >= 109, and you want to check one by one to see if t has its subsequence. In this scenario, how would you change your code?


class IsSubsequence {

    fun isSubsequence(s: String, t: String): Boolean {
        var left = 0
        var right = 0

        while (left < s.length && right < t.length) {

            if (s[left] == t[right]) {
                left++
            }

            right++
        }

        return left == s.length
    }
}

fun main() {
    val solution = IsSubsequence()

    val s1 = "abc"
    val t1 = "ahbgdc"
    println(solution.isSubsequence(s1, t1))
    // true

    val s2 = "axc"
    val t2 = "ahbgdc"
    println(solution.isSubsequence(s2, t2))
    // false

    val s3 = ""
    val t3 = "ahbgdc"
    println(solution.isSubsequence(s3, t3))
    // true

    val s4 = "ace"
    val t4 = "abcde"
    println(solution.isSubsequence(s4, t4))
    // true

    val s5 = "aec"
    val t5 = "abcde"
    println(solution.isSubsequence(s5, t5))
    // false
}