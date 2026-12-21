 
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Step 1: Count total nodes
        int count = 0;
        ListNode temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        // Step 2: Find position of previous node
        int position = count - n;

        // Step 3: Handle deletion of head node
        if (position == 0) {
            return head.next;
        }

        // Step 4: Reach the previous node
        temp = head;

        for (int i = 1; i < position; i++) {
            temp = temp.next;
        }

        // Step 5: Remove the nth node
        temp.next = temp.next.next;

        return head;
    }
}
