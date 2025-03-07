package DSA2.LinkedList.DeepCopyList;

import DSA2.LinkedList.*;

public class main {
    static ListNode makeDeepCopy (ListNode head) {
        
        ListNode newHead = new ListNode (head.val);
        ListNode pointer1 = head.next;
        ListNode pointer2 = newHead;
        
        while (pointer1!=null) {
            ListNode tmpHead = new ListNode(pointer1.val);
            pointer2.next = tmpHead;
            pointer1 = pointer1.next;
            pointer2 = pointer2.next;
        }

        return newHead;

    } 

    public static void main (String[] args) {
        ListNode head = new ListNode(1);
        ListNode body = new ListNode(2);
        head.next = body;
        ListNode tail = new ListNode(3);
        body.next = tail;

        head.print();

        ListNode newHead = makeDeepCopy(head);
        newHead.print();

    }

}
