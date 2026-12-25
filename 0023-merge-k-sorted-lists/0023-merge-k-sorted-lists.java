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
 class Pair implements Comparable<Pair>{
    int key;
    ListNode root;
    Pair(int key, ListNode root){
        this.key=key;
        this.root=root;
    }
    public int compareTo(Pair that){
        return this.key - that.key;
    }
 }
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null || lists.length==0) return null;
        
        PriorityQueue<Pair> q = new PriorityQueue<>();
        for(ListNode l : lists){
           if(l!=null){
             q.offer(new Pair(l.val, l));
           }
        }
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while(!q.isEmpty()){
            ListNode node = q.poll().root;
            temp.next=node;
            temp=temp.next;
            node = node.next;
            if(node!=null) q.offer(new Pair(node.val, node));
        }
        return dummy.next;
    }
}