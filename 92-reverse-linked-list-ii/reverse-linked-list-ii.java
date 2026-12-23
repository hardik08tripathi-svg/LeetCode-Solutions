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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ArrayList<ListNode> ans = new ArrayList<>();
        ListNode temp = head;
        while(temp!=null){
            ans.add(temp);
            temp = temp.next;
        }
        int a = left-1;
        int b = right-1;
        while(a<b){
            ListNode t1 = ans.get(a);
            ListNode t2 = ans.get(b);
            ans.set(a,t2);
            ans.set(b,t1);
            a++;
            b--;
        }
        for(int i = 0; i<ans.size(); i++){
            ans.get(i).next = (i==ans.size()-1) ? null : ans.get(i+1);
        }
        return ans.get(0);
    }
}