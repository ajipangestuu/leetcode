package leetcode;

import java.util.Scanner;

public class Solution {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        int carry = 0;

        while (l1 != null || l2 != null || carry > 0) {

            int nilai1 = (l1 != null) ? l1.val : 0;
            int nilai2 = (l2 != null) ? l2.val : 0;

            int total = nilai1 + nilai2 + carry;

            int digit = total % 10;
            carry = total / 10;

            current.next = new ListNode(digit);
            current = current.next;

            if (l1 != null) {
                l1 = l1.next;
            }

            if (l2 != null) {
                l2 = l2.next;
            }
        }

        return dummy.next;
    }

    // Mengubah input angka menjadi Linked List terbalik
    public static ListNode buatLinkedList(String angka) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int i = angka.length() - 1; i >= 0; i--) {

            int digit = Character.getNumericValue(angka.charAt(i));

            current.next = new ListNode(digit);
            current = current.next;
        }

        return dummy.next;
    }

    // Menampilkan Linked List dalam format [0, 0, 0, 1]
    public static void tampilkan(ListNode node) {

        System.out.print("[");

        while (node != null) {

            System.out.print(node.val);

            if (node.next != null) {
                System.out.print(", ");
            }

            node = node.next;
        }

        System.out.println("]");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan l1: ");
        String angka1 = input.nextLine();

        System.out.print("Masukkan l2: ");
        String angka2 = input.nextLine();

        ListNode l1 = buatLinkedList(angka1);
        ListNode l2 = buatLinkedList(angka2);

        Solution sol = new Solution();

        ListNode hasil = sol.addTwoNumbers(l1, l2);

        System.out.print("Input: l1 = ");
        tampilkan(buatLinkedList(angka1));

        System.out.print("       l2 = ");
        tampilkan(buatLinkedList(angka2));

        System.out.print("Output: ");
        tampilkan(hasil);

        input.close();
    }
}