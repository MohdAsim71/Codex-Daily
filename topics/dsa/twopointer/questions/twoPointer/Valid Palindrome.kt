package dsa.twopointer.questions.twoPointer

// 125. Valid Palindrome
// Difficulty: Easy
//
// Problem:
// A string is a palindrome if it reads the same forward and backward
// after:
// 1. Converting all uppercase letters to lowercase.
// 2. Removing all non-alphanumeric characters.
//
// Alphanumeric characters include:
// - Letters (a-z)
// - Numbers (0-9)
//
// Task:
// Given a string s, return true if it is a palindrome;
// otherwise, return false.
//
// Examples:
//
// Example 1:
// Input:  s = "A man, a plan, a canal: Panama"
// Output: true
// Explanation: "amanaplanacanalpanama" is a palindrome.
//
// Example 2:
// Input:  s = "race a car"
// Output: false
// Explanation: "raceacar" is not a palindrome.
//
// Example 3:
// Input:  s = " "
// Output: true
// Explanation: After removing non-alphanumeric characters,
// the string becomes empty ("").
// An empty string is considered a palindrome.
//
// Constraints:
// - 1 <= s.length <= 2 * 10^5
// - s contains only printable ASCII characters.

private class PalindromeSolution {
    fun validPalindrome(s: String): Boolean {
        var left = 0
        var right = s.length - 1

        while (left < right) {

            if (!s[left].isLetterOrDigit()){
                left++
                continue
            }


            if (!s[right].isLetterOrDigit())
            {
             right--
             continue
            }


            if (!s[left].equals(s[right], ignoreCase = true)) {

                return false

            }
            left++
            right--

        }
        return true
    }


}

fun main() {
    val solution = PalindromeSolution()

// Test 1
    println(solution.validPalindrome("A man, a plan, a canal: Panama"))
// Expected: true
// Test 2
    println(solution.validPalindrome("race a car"))
// Expected: false
// Test 3
    println(solution.validPalindrome(" "))
// Expected: true
// Test 4
    println(solution.validPalindrome("0P"))
// Expected: false
// Test 5
    println(solution.validPalindrome("abba"))
// Expected: true
// Test 6
    println(solution.validPalindrome("Madam"))
// Expected: true

}