# 3Sum

- **Platform:** LeetCode
- **Problem:** [#15 3Sum](https://leetcode.com/problems/3sum/)
- **Difficulty:** Medium
- **Topic:** Arrays, Two Pointers, Sorting
- **Language:** Java

## Problem Statement
Given an integer array, find all unique triplets [nums[i], nums[j], nums[k]] such that their sum is 0. The answer must not contain duplicate triplets.

## Example

```
Input: nums = [-1, 0, 1, 2, -1, -4]
Output: [[-1, -1, 2], [-1, 0, 1]]
```

## Approach: Sorting + Two Pointers

1. If the array has fewer than 3 elements, return an empty list.
2. Sort the array.
3. Fix one element using index i, and run two pointers: left = i + 1 and right = n - 1.
4. Skip the element at i if it is the same as the previous one, to avoid duplicate triplets.
5. Calculate sum = nums[i] +