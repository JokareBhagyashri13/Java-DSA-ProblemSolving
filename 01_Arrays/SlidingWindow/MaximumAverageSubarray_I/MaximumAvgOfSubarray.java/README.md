# Maximum Average Subarray I

- **Platform:** LeetCode
- **Problem:** [#643 Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/)
- **Difficulty:** Easy
- **Topic:** Arrays, Sliding Window
- **Language:** Java

## Problem Statement
Given an integer array and an integer k, find the contiguous subarray of length k that has the maximum average value, and return that average.

## Example

```
Input: nums = [1, 12, -5, -6, 50, 3], k = 4
Output: 12.75
```

## Approach: Sliding Window

1. Calculate the sum of the first k elements.
2. Store this sum as maxSum.
3. Slide the window one step at a time from index k to the end.
4. For each step, add the new element nums[i] and subtract the old element nums[i - k].
5. Update maxSum if the current sum is bigger.
6. At the end, return maxSum / k as a double.

## Complexity Analysis

- **Time:** O(n)
- **Space:** O(1)

## Key Learning
- Sliding window technique with a fixed size k.
- Reusing the previous sum instead of recalculating it, which improves brute force O(n * k) to O(n).
- Finding the maximum sum is enough, and the division by k is done only once at the end.
- Cast to double before dividing to avoid integer division.