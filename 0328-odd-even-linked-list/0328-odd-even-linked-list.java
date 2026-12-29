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
        
        if(head == null || head.next == null){

            return head ;
        }

        ListNode oddhead = head ;
        ListNode evenhead = head.next ;

        ListNode even = evenhead ;

        while(evenhead != null && evenhead.next != null){


            oddhead.next = oddhead.next.next ;

            oddhead = oddhead.next ;


            evenhead.next = evenhead.next.next ;

            evenhead = evenhead.next ;
        }

        oddhead.next = even ;

        return head ;
    }
}