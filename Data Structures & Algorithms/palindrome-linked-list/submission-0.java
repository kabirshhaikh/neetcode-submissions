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
    public boolean isPalindrome(ListNode head) {
        if (head == null) {
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;

        // 1 -> 2 -> 3 -> 2 -> 1
        //run fast 2 steps and slow one step,
        //so when while loop gets over slow will point at middle element:
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        //now slow points at node 3 we need to rever everything from here till end:
        ListNode prev = null;
        ListNode curr = slow;

        while (curr != null) {
            ListNode next = curr;
            next = curr.next; //capture remaining link of curr
            curr.next = prev; //let curr point to prev
            prev = curr; //move prev to curr poisiton
            curr = next; //move curr to next position
        }

        //now we have two lists first half is 1 -> 2 -> 3
        //and second half is 3 <- 2 <- 1
        //now run a while loop on both the list and check at each iteration 
        //if both the values are not same then return false
        
        ListNode first = head;

        while (first != null && prev != null) {
            if (first.val != prev.val) {
                return false;
            }

            //else increment both:
            first = first.next;
            prev = prev.next;
        }

        //if we reach here then it mean both half are identical
        //so return true:
        return true;
    }
}