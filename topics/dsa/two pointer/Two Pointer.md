# Two Pointers

## What is the Two Pointers Pattern?

Two Pointers uses two indices that move through a data structure, usually an array, string or linked list, to avoid a nested loop. Each pointer only moves in one direction, so the total work is O(n) instead of O(n²). It works best when the data is sorted or when the problem depends on a relationship between two positions.

## When to Use It

- The array or string is sorted (or can be sorted)
- You need to find a pair, triplet or subarray with a given sum
- You must compare elements from both ends (palindromes)
- You need to modify an array in place (remove duplicates, move zeros)
- You need to merge two sorted sequences
- You need to detect a cycle, find the middle, or remove the nth node from the end in a linked list
- The problem asks for O(1) extra space

## Types of Two Pointers

| Type | Start | Movement | Example |
|---|---|---|---|
| Opposite Ends | `left = 0`, `right = n - 1` | Move toward each other | Two Sum II, Container With Most Water |
| Same Direction (Read/Write) | `slow = 0`, `fast = 0` | Both move forward, `fast` leads | Remove Duplicates, Move Zeros |
| Two Sequences | `i = 0` in A, `j = 0` in B | Advance whichever is smaller | Merge Sorted Arrays, Intersection |
| Fast & Slow (Linked Lists) | `slow = head`, `fast = head` | `slow` moves +1, `fast` moves +2 | Cycle Detection, Middle Node |

## Template 1: Opposite Ends

```kotlin
fun oppositeEnds(a: IntArray, target: Int): IntArray {
    var left = 0
    var right = a.size - 1
    while (left < right) {
        val sum = a[left] + a[right]
        when {
            sum == target -> return intArrayOf(left, right)
            sum < target -> left++     // need a bigger sum
            else -> right--            // need a smaller sum
        }
    }
    return intArrayOf(-1, -1)
}
// Time: O(n)   Space: O(1)
```

## Template 2: Same Direction (Read / Write)

```kotlin
fun sameDirection(nums: IntArray): Int {
    var slow = 0

    for (fast in nums.indices) {
        if (/* condition to keep nums[fast] */) {
            nums[slow] = nums[fast]
            slow++
        }
    }

    return slow
}
// Time: O(n)   Space: O(1)
```

## Template 3: Two Sequences

```kotlin
fun twoSequences(a: IntArray, b: IntArray) {
    var i = 0
    var j = 0
    while (i < a.size && j < b.size) {
        when {
            a[i] < b[j] -> i++
            a[i] > b[j] -> j++
            else -> { /* match found */ i++; j++ }
        }
    }
}
// Time: O(n + m)   Space: O(1)
```

## Template 4: Fast & Slow Pointers (Linked Lists)

```kotlin
fun fastAndSlow(head: ListNode?): Boolean {
    var slow = head
    var fast = head
    while (fast?.next != null) {
        slow = slow?.next
        fast = fast.next?.next
        if (slow === fast) return true // cycle detected
    }
    return false
}
// Time: O(n)   Space: O(1)
```

---

## Core Examples

### Example 1: Two Sum II (Sorted Array) — LC 167

```kotlin
fun twoSumSorted(numbers: IntArray, target: Int): IntArray {
    var l = 0
    var r = numbers.size - 1
    while (l < r) {
        val sum = numbers[l] + numbers[r]
        if (sum == target) return intArrayOf(l + 1, r + 1)  // 1-indexed
        if (sum < target) l++ else r--
    }
    return intArrayOf()
}
// Time: O(n)   Space: O(1)
```

### Example 2: Valid Palindrome — LC 125

```kotlin
fun isPalindrome(s: String): Boolean {
    var l = 0
    var r = s.length - 1
    while (l < r) {
        // HIGHLIGHT: Skip non-alphanumeric characters
        while (l < r && !s[l].isLetterOrDigit()) l++
        while (l < r && !s[r].isLetterOrDigit()) r--
        if (s[l].lowercaseChar() != s[r].lowercaseChar()) return false
        l++
        r--
    }
    return true
}
// Time: O(n)   Space: O(1)
```

### Example 3: Valid Palindrome II (At Most 1 Deletion) — LC 680

```kotlin
fun validPalindrome(s: String): Boolean {
    var left = 0
    var right = s.lastIndex

    while (left < right) {
        if (s[left] != s[right]) {
            // HIGHLIGHT: On first mismatch, try skipping left OR right char once
            return isPalRange(s, left + 1, right) || isPalRange(s, left, right - 1)
        }
        left++
        right--
    }
    return true
}

private fun isPalRange(s: String, start: Int, end: Int): Boolean {
    var l = start
    var r = end
    while (l < r) {
        if (s[l] != s[r]) return false
        l++
        r--
    }
    return true
}
// Time: O(n)   Space: O(1)
```

### Example 4: Remove Duplicates from Sorted Array I — LC 26

```kotlin
fun removeDuplicates(nums: IntArray): Int {
    if (nums.isEmpty()) return 0
    var write = 1
    for (read in 1 until nums.size) {
        if (nums[read] != nums[read - 1]) {
            nums[write] = nums[read]
            write++
        }
    }
    return write
}
// Time: O(n)   Space: O(1)
```

### Example 5: Remove Duplicates from Sorted Array II (Allow at Most 2) — LC 80

```kotlin
fun removeDuplicatesII(nums: IntArray): Int {
    if (nums.size <= 2) return nums.size
    var slow = 2

    for (fast in 2 until nums.size) {
        // HIGHLIGHT: Compare against slow - 2 to allow up to 2 copies
        if (nums[fast] != nums[slow - 2]) {
            nums[slow] = nums[fast]
            slow++
        }
    }
    return slow
}
// Time: O(n)   Space: O(1)
```

### Example 6: Remove Element — LC 27

```kotlin
fun removeElement(nums: IntArray, valToRemove: Int): Int {
    var slow = 0

    for (fast in nums.indices) {
        // HIGHLIGHT: Overwrite only when element should be kept
        if (nums[fast] != valToRemove) {
            nums[slow] = nums[fast]
            slow++
        }
    }
    return slow
}
// Time: O(n)   Space: O(1)
```

### Example 7: Move Zeroes — LC 283

```kotlin
fun moveZeroes(nums: IntArray) {
    var write = 0
    for (read in nums.indices) {
        if (nums[read] != 0) {
            val tmp = nums[write]
            nums[write] = nums[read]
            nums[read] = tmp
            write++
        }
    }
}
// Time: O(n)   Space: O(1)
```

### Example 8: 3Sum — LC 15

```kotlin
fun threeSum(nums: IntArray): List<List<Int>> {
    nums.sort()
    val result = mutableListOf<List<Int>>()
    for (i in 0 until nums.size - 2) {
        // HIGHLIGHT 1: Early exit if smallest number is already > 0
        if (nums[i] > 0) break
        // HIGHLIGHT 2: Skip duplicate fixed elements (look backward at i - 1)
        if (i > 0 && nums[i] == nums[i - 1]) continue

        var l = i + 1
        var r = nums.size - 1
        while (l < r) {
            val sum = nums[i] + nums[l] + nums[r]
            when {
                sum == 0 -> {
                    result.add(listOf(nums[i], nums[l], nums[r]))
                    l++
                    r--
                    while (l < r && nums[l] == nums[l - 1]) l++
                    while (l < r && nums[r] == nums[r + 1]) r--
                }
                sum < 0 -> l++
                else -> r--
            }
        }
    }
    return result
}
// Time: O(n²)   Space: O(1) extra (ignoring output)
```

### Example 9: 3Sum Closest — LC 16

```kotlin
import kotlin.math.abs

fun threeSumClosest(nums: IntArray, target: Int): Int {
    nums.sort()
    // HIGHLIGHT 1: Initialize with first 3 elements (never 0)
    var closestSum = nums[0] + nums[1] + nums[2]

    for (i in 0 until nums.size - 2) {
        if (i > 0 && nums[i] == nums[i - 1]) continue
        var left = i + 1
        var right = nums.lastIndex

        while (left < right) {
            val currentSum = nums[i] + nums[left] + nums[right]
            // HIGHLIGHT 2: Exact match = distance 0, return immediately
            if (currentSum == target) return currentSum

            if (abs(currentSum - target) < abs(closestSum - target)) {
                closestSum = currentSum
            }
            if (currentSum < target) left++ else right--
        }
    }
    return closestSum
}
// Time: O(n²)   Space: O(1) extra
```

### Example 10: 4Sum — LC 18

```kotlin
fun fourSum(nums: IntArray, target: Int): List<List<Int>> {
    val result = mutableListOf<List<Int>>()
    nums.sort()

    for (i in 0 until nums.size - 3) {
        if (i > 0 && nums[i] == nums[i - 1]) continue

        for (j in i + 1 until nums.size - 2) {
            if (j > i + 1 && nums[j] == nums[j - 1]) continue

            var left = j + 1
            var right = nums.lastIndex

            while (left < right) {
                // HIGHLIGHT: Convert to Long to avoid integer overflow
                val sum = nums[i].toLong() + nums[j] + nums[left] + nums[right]
                when {
                    sum == target.toLong() -> {
                        result.add(listOf(nums[i], nums[j], nums[left], nums[right]))
                        left++
                        right--
                        while (left < right && nums[left] == nums[left - 1]) left++
                        while (left < right && nums[right] == nums[right + 1]) right--
                    }
                    sum < target -> left++
                    else -> right--
                }
            }
        }
    }
    return result
}
// Time: O(n³)   Space: O(1) extra (ignoring output)
```

### Example 11: Container With Most Water — LC 11

```kotlin
fun maxArea(height: IntArray): Int {
    var l = 0
    var r = height.size - 1
    var best = 0
    while (l < r) {
        val area = minOf(height[l], height[r]) * (r - l)
        best = maxOf(best, area)
        // HIGHLIGHT: Move the shorter wall; moving the taller one cannot help
        if (height[l] < height[r]) l++ else r--
    }
    return best
}
// Time: O(n)   Space: O(1)
```

### Example 12: Trapping Rain Water — LC 42

```kotlin
fun trap(height: IntArray): Int {
    var l = 0
    var r = height.size - 1
    var leftMax = 0
    var rightMax = 0
    var water = 0
    while (l < r) {
        // HIGHLIGHT: Always process the side with the smaller wall
        if (height[l] < height[r]) {
            if (height[l] >= leftMax) leftMax = height[l]
            else water += leftMax - height[l]
            l++
        } else {
            if (height[r] >= rightMax) rightMax = height[r]
            else water += rightMax - height[r]
            r--
        }
    }
    return water
}
// Time: O(n)   Space: O(1)
```

### Example 13: Squares of a Sorted Array — LC 977

```kotlin
import kotlin.math.abs

fun sortedSquares(nums: IntArray): IntArray {
    val result = IntArray(nums.size)
    var left = 0
    var right = nums.lastIndex
    var pos = nums.lastIndex // HIGHLIGHT: Fill from back to front

    while (left <= right) {
        if (abs(nums[left]) > abs(nums[right])) {
            result[pos] = nums[left] * nums[left]
            left++
        } else {
            result[pos] = nums[right] * nums[right]
            right--
        }
        pos--
    }
    return result
}
// Time: O(n)   Space: O(n) for output
```

### Example 14: Boats to Save People — LC 881

```kotlin
fun numRescueBoats(people: IntArray, limit: Int): Int {
    people.sort()
    var left = 0
    var right = people.lastIndex
    var boats = 0

    while (left <= right) {
        // HIGHLIGHT: Lightest only boards if they fit with the heaviest
        if (people[left] + people[right] <= limit) {
            left++
        }
        right-- // Heaviest always takes a boat
        boats++
    }
    return boats
}
// Time: O(n log n)   Space: O(1) extra
```

### Example 15: Merge Sorted Array (In Place) — LC 88

```kotlin
fun merge(nums1: IntArray, m: Int, nums2: IntArray, n: Int) {
    var i = m - 1          // last real element in nums1
    var j = n - 1          // last element in nums2
    var k = m + n - 1      // last position in nums1
    while (j >= 0) {
        // HIGHLIGHT: Fill from the back so nothing is overwritten
        if (i >= 0 && nums1[i] > nums2[j]) {
            nums1[k--] = nums1[i--]
        } else {
            nums1[k--] = nums2[j--]
        }
    }
}
// Time: O(m + n)   Space: O(1)
```

### Example 16: Intersection of Two Arrays II — LC 350

```kotlin
fun intersect(nums1: IntArray, nums2: IntArray): IntArray {
    nums1.sort()
    nums2.sort()
    val result = mutableListOf<Int>()
    var i = 0
    var j = 0

    while (i < nums1.size && j < nums2.size) {
        when {
            nums1[i] == nums2[j] -> {
                result.add(nums1[i])
                i++
                j++
            }
            // HIGHLIGHT: Advance the pointer with the smaller value
            nums1[i] < nums2[j] -> i++
            else -> j++
        }
    }
    return result.toIntArray()
}
// Time: O(n log n + m log m)   Space: O(1) extra
```

### Example 17: Is Subsequence — LC 392

```kotlin
fun isSubsequence(s: String, t: String): Boolean {
    var i = 0
    var j = 0

    while (i < s.length && j < t.length) {
        // HIGHLIGHT: Advance i only on a match; always advance j
        if (s[i] == t[j]) i++
        j++
    }
    return i == s.length
}
// Time: O(n + m)   Space: O(1)
```

### Example 18: Longest Palindromic Substring (Expand from Center) — LC 5

```kotlin
fun longestPalindrome(s: String): String {
    var start = 0
    var maxLen = 0

    fun expand(left: Int, right: Int) {
        var l = left
        var r = right
        while (l >= 0 && r < s.length && s[l] == s[r]) {
            l--
            r++
        }
        val len = r - l - 1
        if (len > maxLen) {
            maxLen = len
            start = l + 1
        }
    }

    for (i in s.indices) {
        expand(i, i)       // odd length
        expand(i, i + 1)   // even length
    }
    return s.substring(start, start + maxLen)
}
// Time: O(n²)   Space: O(1)
```

### Example 19: Sort Colors (Dutch National Flag) — LC 75

```kotlin
fun sortColors(nums: IntArray) {
    var low = 0
    var mid = 0
    var high = nums.size - 1
    while (mid <= high) {
        when (nums[mid]) {
            0 -> { swap(nums, low, mid); low++; mid++ }
            1 -> mid++
            // HIGHLIGHT: Do NOT move mid here (swapped value from high is unchecked)
            else -> { swap(nums, mid, high); high-- }
        }
    }
}

fun swap(a: IntArray, i: Int, j: Int) {
    val t = a[i]; a[i] = a[j]; a[j] = t
}
// Time: O(n)   Space: O(1)
```

### Example 20: Reverse Vowels of a String — LC 345

```kotlin
fun reverseVowels(s: String): String {
    val chars = s.toCharArray()
    val vowels = setOf('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U')
    var left = 0
    var right = chars.lastIndex

    while (left < right) {
        // HIGHLIGHT: Move each pointer until it lands on a vowel
        while (left < right && chars[left] !in vowels) left++
        while (left < right && chars[right] !in vowels) right--

        val temp = chars[left]
        chars[left] = chars[right]
        chars[right] = temp
        left++
        right--
    }
    return String(chars)
}
// Time: O(n)   Space: O(n) for char array
```

### Example 21: Backspace String Compare — LC 844

```kotlin
fun backspaceCompare(s: String, t: String): Boolean {
    var i = s.lastIndex
    var j = t.lastIndex

    while (i >= 0 || j >= 0) {
        i = nextValidIndex(s, i)
        j = nextValidIndex(t, j)

        if (i >= 0 && j >= 0 && s[i] != t[j]) return false
        // HIGHLIGHT: One string ended while the other still has a valid char
        if ((i >= 0) != (j >= 0)) return false

        i--
        j--
    }
    return true
}

private fun nextValidIndex(str: String, start: Int): Int {
    var idx = start
    var skip = 0
    while (idx >= 0) {
        when {
            str[idx] == '#' -> { skip++; idx-- }
            skip > 0 -> { skip--; idx-- }
            else -> break
        }
    }
    return idx
}
// Time: O(n + m)   Space: O(1)
```

### Example 22: String Compression — LC 443

```kotlin
fun compress(chars: CharArray): Int {
    var slow = 0
    var fast = 0

    while (fast < chars.size) {
        val currentChar = chars[fast]
        var count = 0

        // HIGHLIGHT: Group identical consecutive characters
        while (fast < chars.size && chars[fast] == currentChar) {
            fast++
            count++
        }

        chars[slow++] = currentChar
        if (count > 1) {
            for (digit in count.toString()) {
                chars[slow++] = digit
            }
        }
    }
    return slow
}
// Time: O(n)   Space: O(1)
```

### Example 23: Linked List Cycle I & II — LC 141, 142

```kotlin
fun detectCycle(head: ListNode?): ListNode? {
    var slow = head
    var fast = head

    while (fast?.next != null) {
        slow = slow?.next
        fast = fast.next?.next
        if (slow === fast) {
            // HIGHLIGHT: Reset one pointer to head and advance both by 1 to find cycle start
            var ptr = head
            while (ptr !== slow) {
                ptr = ptr?.next
                slow = slow?.next
            }
            return ptr
        }
    }
    return null
}
// Time: O(n)   Space: O(1)
```

### Example 24: Remove Nth Node From End — LC 19

```kotlin
fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
    // HIGHLIGHT: Dummy node handles removing the head cleanly
    val dummy = ListNode(0).apply { next = head }
    var slow: ListNode? = dummy
    var fast: ListNode? = dummy

    repeat(n) { fast = fast?.next }

    while (fast?.next != null) {
        slow = slow?.next
        fast = fast?.next
    }
    slow?.next = slow?.next?.next
    return dummy.next
}
// Time: O(n)   Space: O(1)
```

### Example 25: Find the Duplicate Number (Array as Linked List) — LC 287

```kotlin
fun findDuplicate(nums: IntArray): Int {
    var slow = nums[0]
    var fast = nums[0]

    // Phase 1: Find meeting point inside the cycle
    do {
        slow = nums[slow]
        fast = nums[nums[fast]]
    } while (slow != fast)

    // Phase 2: Find cycle entrance (the duplicate number)
    slow = nums[0]
    while (slow != fast) {
        slow = nums[slow]
        fast = nums[fast]
    }
    return slow
}
// Time: O(n)   Space: O(1)
```

---

## Problem Cheat Sheet

| Problem | Type | Key Idea |
|---|---|---|
| Two Sum II (sorted) | Opposite ends | Sum too small: move left; too big: move right |
| 3Sum / 3Sum Closest / 4Sum | Sort + opposite ends | Fix one (or two) numbers, two pointers for the rest, skip duplicates; use `Long` for 4Sum |
| Valid Palindrome I & II | Opposite ends | Compare ends, skip non-alphanumeric; for II, try skipping left or right on first mismatch |
| Container With Most Water | Opposite ends | Always move the shorter wall |
| Trapping Rain Water | Opposite ends | Track max from the smaller side |
| Squares of a Sorted Array | Opposite ends | Fill result array from back to front using larger `abs` value |
| Boats to Save People | Opposite ends | Pair heaviest with lightest if they fit; heaviest always takes a boat |
| Reverse Vowels | Opposite ends | Advance both pointers until each lands on a vowel, then swap |
| Remove Duplicates I & II | Read / write | Write when value changes (I) or differs from `slow - 2` (II) |
| Remove Element | Read / write | Write only when `nums[fast] != val` |
| Move Zeroes | Read / write | Write non-zeros forward via swap |
| String Compression | Read / write | Count consecutive duplicates with `fast`, write char + digits at `slow` |
| Sort Colors | Three pointers | Dutch flag: `low`, `mid`, `high` (don't increment `mid` after swapping with `high`) |
| Merge Sorted Array | Two sequences | Fill from the back so nothing is overwritten |
| Intersection of Two Arrays | Two sequences | Advance the smaller pointer; record & advance both on match |
| Is Subsequence | Two sequences | Always advance `j`; advance `i` only on match |
| Backspace String Compare | Two sequences | Walk both strings backward, skipping `#` deletions |
| Longest Palindromic Substring | Expand from center | Try each center, odd and even |
| Linked List Cycle I & II | Fast & slow | Move +1 and +2; for cycle start, reset one pointer to `head` and move both +1 |
| Remove Nth Node From End | Fast & slow | Use dummy node + fixed gap of `n` steps |
| Find the Duplicate Number | Fast & slow | Treat array values as `next` pointers and run cycle detection |

## Why Moving the Pointer is Safe

- In Two Sum II, if the sum is too small, `a[left]` paired with any smaller right value will be even smaller, so `left` can never be part of the answer
- In Container With Most Water, the area is limited by the shorter wall, so moving the taller wall can only shrink the width without raising the height
- Always be able to explain why discarding a position cannot lose the answer
- This reasoning is what makes the O(n) solution correct

## Common Mistakes

- Using two pointers on an unsorted array when order matters (sort first or use a HashMap)
- Using `left <= right` when `left < right` is needed (and the other way around)
- Not skipping duplicates in 3Sum/4Sum, which gives repeated triplets/quadruplets
- Moving the wrong pointer when values are equal
- Forgetting to handle empty arrays or a single element
- Overwriting values in an in-place merge by filling from the front
- Sorting changes indices, so use a HashMap if the original indices are required
- Incrementing `mid` after swapping with `high` in Sort Colors (the swapped-in value hasn't been checked yet)

## Complexity Summary

| Approach | Time | Space |
|---|---|---|
| Brute force nested loops | O(n²) | O(1) |
| Two pointers on sorted data | O(n) | O(1) |
| Sort + two pointers | O(n log n) | O(1) or O(log n) |
| Sort + fix one + two pointers (3Sum) | O(n²) | O(1) |
| Sort + fix two + two pointers (4Sum) | O(n³) | O(1) |
| HashMap alternative (Two Sum) | O(n) | O(n) |

## Practice Problems

- Two Sum II - Input Array Is Sorted
- Valid Palindrome / Valid Palindrome II
- Remove Duplicates from Sorted Array I and II
- Remove Element
- Move Zeroes
- 3Sum, 3Sum Closest, 3Sum Smaller, 4Sum
- Container With Most Water
- Trapping Rain Water
- Sort Colors
- Merge Sorted Array
- Intersection of Two Arrays I & II
- Is Subsequence
- Squares of a Sorted Array
- Boats to Save People
- Reverse String / Reverse Vowels of a String / Reverse Words in a String
- Backspace String Compare
- String Compression
- Longest Palindromic Substring
- Linked List Cycle I & II
- Middle of the Linked List
- Remove Nth Node From End of List
- Find the Duplicate Number

## Key Takeaways

- Two pointers turns many O(n²) problems into O(n)
- Opposite ends works on sorted data and symmetric checks
- Read / write pointers modify arrays in place
- Two sequences merge or compare sorted inputs
- Fast & slow pointers solve linked list cycle, midpoint, and nth-from-end problems in O(1) space
- Always know why moving a pointer cannot skip the answer
- Sort first when the problem allows it, and skip duplicates