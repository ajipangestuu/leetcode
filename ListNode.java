
public class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode kodedumi = new ListNode(0);
        ListNode current = kodedumi;
        int carry = 0;

        while (l1 != null || l2 != null) {
            int nilai1 = (l1 != null) ? l1.val : 0;
            int nilai2 = (l1 != null) ? l1.val : 0;
            int totalan = nilai1 + nilai2 + carry;

            int digit = totalan % 10;
            carry = totalan / 10;

            current.next = new ListNode(digit);
            current = current.next;

            if (l1 != null)
                l1 = l1.next;

            if (l2 != null)
                l2 = l2.next;
        }
        if (carry > 0) {
            current.next = new ListNode(carry);
        }
        return kodedumi;
    }
}