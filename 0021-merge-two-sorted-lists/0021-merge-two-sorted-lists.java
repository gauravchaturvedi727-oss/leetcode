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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null && list2 == null){
            return list1;
        }
        if(list1 == null){
            if(list2 != null){
                return list2;
            }
        }
        ListNode curr = list1;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = list2;
        while(true){
            curr = list1;
            boolean swapped = false;
            while(curr.next != null){
                if(curr.val > curr.next.val){
                    int temp = curr.val;
                    curr.val = curr.next.val;
                    curr.next.val = temp;
                    swapped = true;
                }
                curr = curr.next;
            }
            if(!swapped){
                break;
            }
        }

        return list1;
    }
}