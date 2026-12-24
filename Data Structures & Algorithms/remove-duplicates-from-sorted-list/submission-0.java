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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode p1 = dummy.next;
        ListNode p2 = dummy.next.next;

        while (p1 != null) {
            if (p2 != null && p2.val == p1.val) {
                //increment p2 until its value is == p1.val
                while (p2 != null && p2.val == p1.val) {
                    p2 = p2.next;
                }

                //now let p1.next point p2:
                p1.next = p2;
            }

            //advance p1:
            p1 = p1.next;

            if (p2 != null) {
                p2 = p2.next;
            }
        }

        return dummy.next;
    }
}

// so here i will use two pointers dummy == null and set it as dummy.next = head.
// then i will use two pointers pointer1 and pointer2.
// pointer1 will point ad dummy.next meaning head.
// and pointer2 will point dummy.next.next meaning one node ahead of head.

// then i will run a while loop (p1 != null)
// because when p1 is null then that means the dummy.next can be returned with a non duplicate
// chain.

// inside while loop i will check:
// -> if p2.val == p1.val
// then p2 = p2.next
// and p1.next point at p2 which is now advanced and then increment p1 = p1.next.

// otherwise p1 increment and p2 also increment.

// after while loop is done return dummy.next;
