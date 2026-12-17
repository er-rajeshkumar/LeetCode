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
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();
        int size = 0;
        while(head != null && head.next != null){
            odd.add(head.val);
            head = head.next;
            even.add(head.val);
            head = head.next;
        }
        if(head != null){
            odd.add(head.val);
        }
        ListNode node = new ListNode();
        ListNode temp = node;
        //ading the list to nodes then return that
        for(int val : odd){
            temp.next = new ListNode(val);
            temp = temp.next;
        }
        for(int val : even){
            temp.next = new ListNode(val);
            temp = temp.next;
        }
        return node.next;
    }
}