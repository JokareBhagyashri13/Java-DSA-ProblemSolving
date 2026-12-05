# Trapping Rain Water

- **Platform:** LeetCode
- **Problem:** [#42 Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- **Difficulty:** Hard
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Problem Statement
Given an array where each element is the height of a bar (width 1), find how many units of water can be trapped between the bars after rain.

## Example

```
Input: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
Output: 6
```

## Approach: Two Pointers (l and r)

1. Keep two pointers: l = 0 and r = n - 1.
2. Keep two variables: leftmax and rightmax, to store the tallest bar seen from each side.
3. Traverse while l < r.
4. Update leftmax with height[l] and rightmax with height[r].
5. If leftmax < rightmax, water at l depends on leftmax. Add leftmax - height[l] to the answer, then move l forward.
6. Otherwise, water at r depends on rightmax. Add rightmax - height[r] to the answer, then move r backward.
7. At the end, ans holds the total trapped water.

## Complexity Analysis

- **Time:** O(n)
- **Space:** O(1)

## Key Learning
- Water above a bar = (smaller of the left max and right max) - bar height.
- Always process the side with the smaller max, because that side decides the water level.
- Optimizing from O(n) extra space (prefix and suffix arrays) to O(1) using two pointers.