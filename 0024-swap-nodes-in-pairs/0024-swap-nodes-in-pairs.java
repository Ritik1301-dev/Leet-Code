class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            ListNode third = second.next;

            prev.next = second;
            second.next = first;
            first.next = third;

            prev = first;
        }

        return dummy.next;
    }
}