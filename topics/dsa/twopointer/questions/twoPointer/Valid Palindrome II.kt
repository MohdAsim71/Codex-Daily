package dsa.twopointer.questions.twoPointer

// 680. Valid Palindrome II
// Difficulty: Easy
//
// Problem:
// Given a string s, determine whether it can become a palindrome
// by deleting at most ONE character.
//
// A palindrome is a string that reads the same forward and backward.
//
// Task:
// Return true if the string can be a palindrome after deleting
// at most one character; otherwise, return false.
//
// Examples:
//
// Example 1:
// Input:  s = "aba"
// Output: true
// Explanation: The string is already a palindrome.
//
// Example 2:
// Input:  s = "abca"
// Output: true
// Explanation: Delete the character 'c' to get "aba",
// which is a palindrome.
//
// Example 3:
// Input:  s = "abc"
// Output: false
// Explanation: Even after deleting one character,
// the remaining string cannot become a palindrome.
//
// Constraints:
// - 1 <= s.length <= 10^5
// - s consists of lowercase English letters.


private class ValidPalindromeSolution {

    fun validPalindrome(s: String): Boolean {
        var left = 0
        var right = s.length - 1

        while (left < right) {

            if (s[left] != s[right]) {
                return isPalindrome(s, left + 1, right) ||
                        isPalindrome(s, left, right - 1)
            }

            left++
            right--
        }

        return true
    }

    private fun isPalindrome(s: String, left: Int, right: Int): Boolean {
        var start = left
        var end = right

        while (start < end) {
            if (s[start] != s[end]) {
                return false
            }

            start++
            end--
        }

        return true
    }
}

fun main() {
    val solution = ValidPalindromeSolution()

// Test 1
    println(solution.validPalindrome("aba"))
// Expected: true
// Test 2
    println(solution.validPalindrome("abca"))
// Expected: true
// Test 3
    println(solution.validPalindrome("abc"))
// Expected: false
// Test 4
    println(solution.validPalindrome("deeee"))
// Expected: true
// Test 5
    println(solution.validPalindrome("cbbcc"))
// Expected: true
// Test 6
    println(solution.validPalindrome("abcd"))
    println(solution.validPalindrome("naman"))
// Expected: false

}
