# Two Sum

- **Platform:** LeetCode
- **Problem:** [#1 Two Sum](https://leetcode.com/problems/two-sum/)
- **Difficulty:** Easy
- **Topic:** Arrays, HashMap
- **Language:** Java

## Problem Statement
Given an array of integers and a target, find the indices of two numbers whose sum equals the target.

## Example

Input: nums = [3, 2, 4], target = 6
Output: [1, 2]


## Approach: HashMap

1. Traverse the array.
2. Calculate the complement: target - nums[i].
3. Check whether the complement exists in the HashMap.
4. If found, return both indices.
5. Otherwise, store the current element and its index.

## Complexity Analysis

- **Time:** O(n) average
- **Space:** O(n)

## Key Learning
- HashMap key-value pairs.
- Complement technique.
- Optimizing brute force from O(n²) to O(n).