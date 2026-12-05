# Move Zeroes

- **Platform:** LeetCode
- **Problem:** [#283 Move Zeroes](https://leetcode.com/problems/move-zeroes/)
- **Difficulty:** Easy
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Problem Statement
Given an integer array, move all 0s to the end while keeping the order of the non-zero elements. Do it in-place without making a copy of the array.

## Example

```
Input: nums = [0, 1, 0, 3, 12]
Output: [1, 3, 12, 0, 0]
```

## Approach: Two Pointers (i and j)

1. Keep pointer j at 0. It marks the position where the next non-zero element should go.
2. Traverse the array with pointer i.
3. If nums[i] is not zero, swap nums[i] with nums[j].
4. Then move j forward by one.
5. At the end, all non-zero elements are at the front and all zeros are at the end.

## Complexity Analysis

- **Time:** O(n)
- **Space:** O(1)

## Key Learning
- Two pointer technique with i and j.
- In-place swapping without extra space.
- Order of non-zero elements stays the same.