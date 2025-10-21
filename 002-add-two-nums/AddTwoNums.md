# 2. Add Two Numbers

Status: Solved  
Difficulty: Medium

Topics: Linked List, Math  
Companies: (various)

## Problem
You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

## Examples

Example 1  
Input: `l1 = [2,4,3]`, `l2 = [5,6,4]`  
Output: `[7,0,8]`  
Explanation: 342 + 465 = 807.

Example 2  
Input: `l1 = [0]`, `l2 = [0]`  
Output: `[0]`

Example 3  
Input: `l1 = [9,9,9,9,9,9,9]`, `l2 = [9,9,9,9]`  
Output: `[8,9,9,9,0,0,0,1]`

## Constraints
- The number of nodes in each linked list is in the range [1, 100].  
- `0 <= Node.val <= 9`  
- It is guaranteed that the list represents a number that does not have leading zeros.

## Approach / Hint
- Simulate elementary-school addition digit by digit, maintaining a carry.
- Traverse both lists simultaneously. At each step:
  - sum = (val1 if node1 else 0) + (val2 if node2 else 0) + carry
  - new digit = sum % 10
  - carry = sum // 10
- Append the new digit to the result list (use a dummy head to simplify list construction).
- After traversal, if carry > 0, append a final node with carry.

## Pseudocode
```
dummy = ListNode(0)
tail = dummy
carry = 0
p = l1
q = l2
while p != null or q != null:
    x = p.val if p else 0
    y = q.val if q else 0
    total = x + y + carry
    carry = total // 10
    tail.next = ListNode(total % 10)
    tail = tail.next
    if p: p = p.next
    if q: q = q.next
if carry > 0:
    tail.next = ListNode(carry)
return dummy.next
```

## Complexity
- Time: O(max(m, n)) where m and n are the lengths of the input lists.  
- Space: O(max(m, n)) for the output list (not counting input lists).