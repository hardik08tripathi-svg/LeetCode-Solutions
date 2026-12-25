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
    public int pairSum(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
         ArrayList<Integer> brr = new ArrayList<>();
        ListNode temp = head;
        
        while(temp!=null){
            arr.add(temp.val);
            temp = temp.next;
        }
        int i = 0;
        int j = arr.size()-1;
        while(i<j){
            int sum = arr.get(i)+arr.get(j);
            brr.add(sum);
            i++;
            j--;
        }
        int a = brr.get(0);
        int n = brr.size();
        for(int c = 0; c<n; c++){
            if(brr.get(c)>a) a = brr.get(c);
        }
        return a;
    }
}