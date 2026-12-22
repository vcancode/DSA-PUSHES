class Solution {

    // Reverse a linked list
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }

        return prev;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        // Step 1: Reverse both input linked lists
        l1 = reverseList(l1);
        l2 = reverseList(l2);

        // Step 2: Initialize the result linked list
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        int carry = 0;

        // Step 3: Add corresponding digits
        while (l1 != null || l2 != null || carry != 0) {

            // Get current digits (use 0 if a list is exhausted)
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            // Add both digits and previous carry
            int total = val1 + val2 + carry;

            // Extract digit and calculate new carry
            int digit = total % 10;
            carry = total / 10;

            // Create a new node
            curr.next = new ListNode(digit);
            curr = curr.next;

            // Move to next nodes
            if (l1 != null) {
                l1 = l1.next;
            }

            if (l2 != null) {
                l2 = l2.next;
            }
        }

        // Step 4: Reverse result to restore forward order
        return reverseList(dummy.next);
    }
}