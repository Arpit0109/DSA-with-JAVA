
import java.util.Arrays;
import java.util.LinkedList;

public class Lec14_LinkedList2 {

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public boolean detectCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public void RemoveCycle() {
        Node slow = head;
        Node fast = head;
        boolean isCycle = false;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                isCycle = true;
                break;
            }
        }

        if (!isCycle) {
            return;
        }
        slow = head;
        Node prev = null;
        // System.out.println(slow.data);
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        prev.next = null;
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public static void main(String[] args) {

        // Lec14_LinkedList2 ll = new Lec14_LinkedList2();
        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(3);
        // head.next.next.next = head.next;
        // System.out.println(ll.detectCycle());
        // ll.RemoveCycle();
        // System.out.println(ll.detectCycle());
        LinkedList<Integer> ll = new LinkedList<>(Arrays.asList(1, 2, 3, 4));

        // ll.addLast(1);
        // ll.addLast(2);
        // ll.addFirst(0);
        System.out.println(ll);

    }
}
