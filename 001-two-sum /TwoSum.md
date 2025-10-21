# 1. Two Sum

Difficulty: Easy

Topics: Arrays, Hash Table  
Companies: (various)

## Problem
Given an array of integers `nums` and an integer `target`, return indices of the two numbers such that they add up to `target`.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.

## Examples

Example 1
Input: `nums = [2,7,11,15], target = 9`  
Output: `[0,1]`  
Explanation: `nums[0] + nums[1] == 9`

Example 2
Input: `nums = [3,2,4], target = 6`  
Output: `[1,2]`

Example 3
Input: `nums = [3,3], target = 6`  
Output: `[0,1]`

## Constraints
- `2 <= nums.length <= 10^4`  
- `-10^9 <= nums[i] <= 10^9`  
- `-10^9 <= target <= 10^9`  
- Only one valid answer exists.

## Follow-up
Can you come up with an algorithm that is less than O(n^2) time complexity?

## Hints / Approaches

1. Brute force (O(n^2) time, O(1) extra space)  
   - Check every pair (i, j) to see if `nums[i] + nums[j] == target`.

2. Hash table (one-pass) — Recommended (O(n) time, O(n) space)  
   - Iterate through `nums`. For each `num = nums[i]`, compute `need = target - num`.  
   - If `need` exists in the hash map, return indices `[map[need], i]`.  
   - Otherwise store `num` in the map with its index.

## Pseudocode (one-pass)
```
map = {}
for i from 0 to n-1:
    need = target - nums[i]
    if need in map:
        return [map[need], i]
    map[nums[i]] = i
```

## Complexity
- Time: O(n) — each element is visited once in the hash-table approach.  
- Space: O(n) — extra space for the hash table.