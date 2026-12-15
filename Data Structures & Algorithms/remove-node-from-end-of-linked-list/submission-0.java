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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        ListNode p1 = dummy;
        ListNode p2 = dummy;
        dummy.next = head;

        //create gap by moving p1 n times:
        for (int i=0; i<n; i++) {
            p1 = p1.next;
        }

        //now run both the pointers at same speed:
        while (p1.next != null) {
            p1 = p1.next;
            p2 = p2.next;
        }

        //at this point our p2.next points at the node we want to delete:
        p2.next = p2.next.next;

        //now return head, as p1 and p2 got reference from head. So any changes we make to p1 and p2 affects head also:
        return dummy.next;
    }
}

// so here i will use two pointer.
// pointer1 will loop n times from head/
// pointer2 will start from head maintiang the gap.
// now both pointers will move one at a time.
// when p1.next == null that means we are standing at end of linkedlist.
// and p2.next points at node we want to delete.
// so we do p2.next = p2.next.next deleting exactly the next node and connecting p2 to p2's next node reference.


