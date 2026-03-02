
public class Lec14_LinkedList_Q {

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }
    public static Node head;
    static Node tail;
    static Node head2;
    static Node tail2;

    void print() {
        if (head == null) {
            System.out.println("empty");
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void inersition() {

        Node p1 = head;
        Node p2 = head2;

        while (p1 != p2) {

            if (p1 == null) {
                p1 = head2;
            } else {

                p1 = p1.next;
            }
            if (p2 == null) {
                p2 = head;
            } else {

                p2 = p2.next;
            }
        }
        System.out.println(p1.data);

    }

    Node deleteNnode(int m, int n) {
        Node temp = head;
        Node temp2 = head;
        int i = 0, j = 0;

        while (i < m - 1) {
            temp = temp.next;
            i++;
        }
        while (j < n) {
            if (temp.next == null || temp.next.next == null) {
                return head;
            }
            temp.next = temp.next.next;
            j++;
        }
        return head;
    }

    Node swpanode(int x, int y) {

        Node temp = head.next;
        Node prev1 = head;
        Node prev2 = head;
        Node temp2 = head.next;

        if (x == 0 || y == 0) {
            return head;
        }

        int i = 0, j = 0;
        while (i < x - 2) {
            temp = temp.next;
            prev1 = prev1.next;
            i++;
        }
        while (j < y - 2) {
            temp2 = temp2.next;
            prev2 = prev2.next;
            j++;
        }
        Node temp3 = temp2.next;
        prev1.next = temp2;
        temp2.next = temp.next;
        prev2.next = temp;
        temp.next = temp3;

        return head;
    }

    Node mergeTwoLists(Node head1, Node head2) {
        Node dummy = new Node(-1);
        Node tail = dummy;

        while (head1 != null && head2 != null) {
            if (head1.data < head2.data) {
                tail.next = head1;
                tail = tail.next;
                head1 = head1.next;
            } else {
                tail.next = head2;
                tail = tail.next;
                head2 = head2.next;
            }
        }

        while (head1 != null) {
            tail.next = head1;
            tail = tail.next;
            head1 = head1.next;

        }
        while (head2 != null) {
            tail.next = head2;
            tail = tail.next;
            head2 = head2.next;

        }

        return dummy.next;

    }

    Node mergeKLists(Node[] list) {

        if (list == null || list.length == 0) {
            return null;
        }
        Node result = list[0];

        for (int i = 1; i < list.length; i++) {
            result = mergeTwoLists(result, list[i]);
        }

        return result;
    }

    public static void main(String[] args) {

        // Node commonNode = new Node(6);
        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(3);
        // head.next.next.next = commonNode;
        // head.next.next.next.next = new Node(7);
        // head2 = new Node(4);
        // head2.next = new Node(5);
        // head2.next.next = commonNode;
        Lec14_LinkedList_Q ll = new Lec14_LinkedList_Q();
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);

        // ll.print();

        // head = ll.deleteNnode(2, 2);
        // ll.swpanode(2, 4);
        // ll.print();

        Node l1 = new Node(1);
        l1.next = new Node(7);

        Node l2 = new Node(6);
        l2.next = new Node(8);

        Node l3 = new Node(9);
        l3.next = new Node(11);

        Node list[] = {l1, l2, l3};

        Node result = ll.mergeKLists(list);

        while (result != null) {
            System.out.print(result.data + " ");
            result = result.next;
        }

    }
}
