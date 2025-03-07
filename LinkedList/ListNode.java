package DSA2.LinkedList;

public class ListNode {
    public int val;
    public ListNode next;
    
    public ListNode (int val) {
        this.val = val;
        this.next = null;
    }

    public void print () {
        ListNode tmp = this;
        while (tmp!=null) {
            if (tmp.next!=null) {
                System.out.print(tmp.val+"=>");
            } else
                System.out.println(tmp.val);
            tmp = tmp.next;
        }
    }

}
