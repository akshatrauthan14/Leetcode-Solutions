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
        List<Integer> lst = new ArrayList<>();
        ListNode temp = head;
        while(temp != null){
            lst.add(temp.val);
            temp = temp.next;
        }
        int n = lst.size();
        int[] ans = new int[n];
        //stack of indices
        Stack<Integer> st = new Stack<>(); 
        for(int i = 0; i<n; i++){
            //for each index, find next greatrr
            while(!st.isEmpty() && lst.get(i) > lst.get(st.peek())){
                ans[st.pop()] = lst.get(i);
            }
            st.push(i);
        }
        return ans;
    }
}
