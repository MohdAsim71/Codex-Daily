package dsa.twopointer.questions.twoPointer

//844. Backspace String Compare
//Easy
//
//Topics
//premium lock icon
//Companies
//Given two strings s and t, return true if they are equal when both are typed into empty text editors.
// '#' means a backspace character.
//
//Note that after backspacing an empty text, the text will continue empty.
//
//
//
//Example 1:
//
//Input: s = "ab#c", t = "ad#c"
//Output: true
//Explanation: Both s and t become "ac".
//Example 2:
//
//Input: s = "ab##", t = "c#d#"
//Output: true
//Explanation: Both s and t become "".
//Example 3:
//
//Input: s = "a#c", t = "b"
//Output: false
//Explanation: s becomes "c" while t becomes "b".
//
//
//Constraints:
//
//1 <= s.length, t.length <= 200
//s and t only contain lowercase letters and '#' characters.
//
//
//Follow up: Can you solve it in O(n) time and O(1) space?


class BackspaceStringCompare {

    fun backspaceCompare(s: String, t: String): Boolean {
        var left = s.lastIndex
        var right = t.lastIndex

        while (left >= 0 || right >= 0) {

            var skipS = 0
            var skipT = 0

            // Skip characters in string s
            while (left >= 0) {
                if (s[left] == '#') {
                    skipS++
                    left--
                } else if (skipS > 0) {
                    skipS--
                    left--
                } else {
                    break
                }
            }

            // Skip characters in string t
            while (right >= 0) {
                if (t[right] == '#') {
                    skipT++
                    right--
                } else if (skipT > 0) {
                    skipT--
                    right--
                } else {
                    break
                }
            }

            // Compare remaining characters
            if (left >= 0 && right >= 0 && s[left] != t[right]) {
                return false
            }

            // One string has remaining characters
            if ((left >= 0) != (right >= 0)) {
                return false
            }

            left--
            right--
        }

        return true
    }
}

fun main() {
    val solution = BackspaceStringCompare()

    val s1 = "ab#c"
    val t1 = "ad#c"
    println(solution.backspaceCompare(s1, t1))
    // true

    val s2 = "ab##"
    val t2 = "c#d#"
    println(solution.backspaceCompare(s2, t2))
    // true

    val s3 = "a#c"
    val t3 = "b"
    println(solution.backspaceCompare(s3, t3))
    // false

    val s4 = "abc#d"
    val t4 = "abzz##d"
    println(solution.backspaceCompare(s4, t4))
    // true

    val s5 = "a##c"
    val t5 = "#a#c"
    println(solution.backspaceCompare(s5, t5))
    // true
}