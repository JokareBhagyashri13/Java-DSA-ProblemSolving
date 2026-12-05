# Sort Colors

- **Platform:** LeetCode
- **Problem:** [#75 Sort Colors](https://leetcode.com/problems/sort-colors/)
- **Difficulty:** Medium
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Problem Statement
Given an array containing only 0s, 1s and 2s (red, white, blue), sort it in-place so that same colors are together in the order 0, 1, 2. Do it without using the library sort function.

## Example

```
Input: nums = [0, 1, 0, 2, 0, 1, 1, 2]
Output: [0, 0, 0, 1, 1, 1, 2, 2]
```

## Approach: Three Pointers (Dutch National Flag)

1. Keep three pointers: left = 0, mid = 0, high = n - 1.
2. Traverse while mid <= high.
3. If nums[mid] is 0, swap it with nums[left], then move both mid and left forward.
4. If nums[mid] is 2, swap it with nums[high], then move only high backward.
5. If nums[mid] is 1, just move mid forward.
6. At the end, 0s are at the front, 1s in the middle and 2s at the end.

## Complexity Analysis

- **Time:** O(n)
- **Space:** O(1)

## Key Learning
- Three pointer technique (left, mid, high).
- Sorting in a single pass without extra space.
- After swapping with high, do not move mid, because the swapped element is not checked yet.