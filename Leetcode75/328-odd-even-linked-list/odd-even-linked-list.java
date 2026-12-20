/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummyodd = new ListNode(0);
        ListNode dummyeven = new ListNode(0);

        ListNode dodd = dummyodd;
        ListNode deven = dummyeven;

        ListNode temp = head;
        int index = 1;

        while (temp != null) {
            if (index % 2 == 0) {
                dummyeven.next = temp;
                dummyeven = dummyeven.next;
            } else {
                dummyodd.next = temp;
                dummyodd = dummyodd.next;
            }
            temp = temp.next;
            index++;
        }

        dummyeven.next = null;
        dummyodd.next = deven.next;

        return dodd.next;
    }
}
