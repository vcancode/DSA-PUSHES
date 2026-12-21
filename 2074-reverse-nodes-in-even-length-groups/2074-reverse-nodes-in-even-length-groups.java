
class Solution {

    public ListNode reverselist(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode newhead = reverselist(head.next);

        ListNode front = head.next;
        front.next = head;
        head.next = null;

        return newhead;
    }

    public ListNode reverseEvenLengthGroups(ListNode head) {
        return solve(head, 1);
    }

    public ListNode solve(ListNode head, int k) {

        if (head == null) return null;

        ListNode curr = head;
        int count = 0;

        while (curr != null && count < k) {
            curr = curr.next;
            count++;
        }

        ListNode nextGroup = curr;

        if (count % 2 == 0) {


            ListNode tail = head;

            for (int i = 1; i < count; i++) {
                tail = tail.next;
            }

            tail.next = null;

            
            ListNode newhead = reverselist(head);

           
            head.next = solve(nextGroup, k + 1);

            return newhead;
        }

       ListNode tail = head;

        for (int i = 1; i < count; i++) {
                tail = tail.next;
        }

        tail.next = solve(nextGroup, k + 1);

        return head;
    }
}
