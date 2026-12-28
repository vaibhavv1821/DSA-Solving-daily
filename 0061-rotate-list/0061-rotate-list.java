class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        ListNode str = head;
        ListNode mid = head;
        ListNode end = head;

        int len = 1;

        // Find length and last node
        while (end.next != null) {
            end = end.next;
            len++;
        }

        k = k % len;

        if (k == 0) {
            return head;
        }

        // Make circular
        end.next = str;

        int p = len - k;

        // Find new tail
        for (int i = 1; i < p; i++) {
            mid = mid.next;
        }

        // New head
        ListNode newHead = mid.next;

        // Break circle
        mid.next = null;

        return newHead;
    }
}