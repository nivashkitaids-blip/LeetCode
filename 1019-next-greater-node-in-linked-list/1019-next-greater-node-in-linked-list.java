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
    public int[] nextLargerNodes(ListNode head) {
        int n = 0;
        ListNode temp = head;
        while (temp != null) {
            n++;
            temp = temp.next;
        }
        
        ListNode curr = head;
        int[] ans = new int[n];
        int i=0;
        while(curr!= null && curr.next!=null){

            ListNode a = curr.next;
            while(a!=null){
                if(curr.val<a.val){
                    ans[i] = a.val;
                    break;
                }else{
                    a=a.next;
                }

            }
            curr=curr.next;
            i++;

            
        }
        return ans;


        
    }
}