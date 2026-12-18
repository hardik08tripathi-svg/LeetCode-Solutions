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
    public ListNode swapNodes(ListNode head, int k) {
        // ListNode slow = head;
        // ListNode fast = head;
        // for(int i = 1; i<=k; i++){
        //     fast = fast.next;
        // }
        // while(fast!=null){
        //     slow = slow.next;
        //     fast = fast.next;
        // }
        // fast = head;
        // for(int i = 1; i<= k-1; i++){
        //     fast = fast.next;
        // }
        // int temp = fast.val;
        // fast.val = slow.val;
        // slow.val = temp;
        // return head;
        ListNode slow = head;
        ListNode fast = head;
        ListNode temp = head;
        int l = 0;
        while(temp!=null){
            temp = temp.next;
            l++;
        }
        for(int i = 1; i<k; i++){
            slow = slow.next;
        }
        for(int i = 1; i<=l-k; i++){
            fast = fast.next;
        }
        int x = slow.val;
        slow.val = fast.val;
        fast.val = x;
        return head;
    }
}