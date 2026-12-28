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
    public void reorderList(ListNode head) {
        if (head == null) {
            return;
        }

        // first find the middle point (breaking point) using fast and slow pointers:
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // at this point slow points at node 3, we need to reverse everything from
        // here until end:
        ListNode prev = null;
        ListNode curr = slow.next;
        slow.next = null; // break the connection so that 4 does not point back to 3

        while (curr != null) {
            ListNode next = curr.next; // save reference to remaining linked list
            curr.next = prev; // point current to previous
            prev = curr; // move prev to curr
            curr = next; // move curr to next
        }

        // so that this point we have a reveresed linked list which looks like this:
        //  <-4 <-5 <-6
        // and first half of linked list:
        // 0 -> 1 -> 2 -> 3

        // now i will run a loop on both the linked list's and first add node from
        // first half and then add node from second half (reversed linked list):
        //  0 -> 6 -> 1 -> 5 -> 2 -> 4 -> 3
        // lets call temp and make it point at head:
        // prev already points at head of reversed linked list:
        ListNode temp = head;

        while (temp != null && prev != null) {
            // first save reference to remaining list for both:
            ListNode tempNext = temp.next;
            ListNode prevNext = prev.next;

            temp.next = prev;
            prev.next = tempNext;

            // now move temp to tempnext and prev to prevnext;
            temp = tempNext;
            prev = prevNext;
        }

        // at this point the list looks like:
        // 0 -> 6 -> 1 -> 5 -> 2 -> 4 -> 3 -> null
    }
}
// phase 1:
//            s        f
//  [0, 1, 2, 3, 4, 5, 6]

// phase 2:
// 3 steps to reverse a linkedlist:
// save reference to remaining list
// point curr to prev
// move prev to curr and curr to next

//                    p
//   <- 4  <-  5  <-  6
