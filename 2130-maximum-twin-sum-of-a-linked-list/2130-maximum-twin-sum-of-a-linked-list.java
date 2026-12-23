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
        int n =0;
        ListNode node = head;
        while(node!=null){
            n++;
            node=node.next;
        }
        int sum =0;
        int secondhalf = n/2;
        ListNode mid = head;
        for(int i=0;i<secondhalf;i++){
            mid = mid.next;
        }
        ListNode rev = reverse(mid);
        int maxSum = 0;
        ListNode first = head;
        while(rev!=null){
            maxSum = Math.max(maxSum,first.val+rev.val);
            first = first.next;
            rev = rev.next;
        }
        return maxSum;

        
    }
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr=next;
        }
        return prev;
    }
}