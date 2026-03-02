
public class Lec14_LinkedList_Merge_sort {

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }
    public static Node head;
    public static Node tail;

    static Node FindMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    static Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node mid = FindMid(head);
        Node rightHead = mid.next;
        mid.next = null;

        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);

        return merge(left, right);

    }

    static Node merge(Node head1, Node head2) {
        Node mergeNode = new Node(-1);
        Node temp = mergeNode;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;

        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;

        }

        return mergeNode.next;
    }

    static int size() {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            size++;
        }
        return size;
    }

    static Node Zig_Zag() {

        Node zig_zag = new Node(-1);
        Node temp = zig_zag;

        Node mid = FindMid(head);

        Node prev = null;
        Node curr = mid.next;
        Node next;
        mid.next = null;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node leftHead = head;
        Node rightNode = prev;

        while (rightNode != null && leftHead != null) {
            Node nextLeft = leftHead.next;
            Node nextRight = rightNode.next;

            temp.next = leftHead;
            temp = temp.next;

            temp.next = rightNode;
            temp = temp.next;

            leftHead = nextLeft;
            rightNode = nextRight;
        }
        while (rightNode != null) {
            temp.next = rightNode;
            temp = temp.next;
            rightNode = rightNode.next;
        }
        while (leftHead != null) {
            temp.next = leftHead;
            temp = temp.next;
            leftHead = leftHead.next;
        }

        return zig_zag.next;

    }

    static void print() {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // LinkedList<Integer> ll = new LinkedList<>(Arrays.asList(1, 5, 2, 7));
        // System.out.println(ll);
        head = new Node(1);
        head.next = new Node(5);
        head.next.next = new Node(2);
        head.next.next.next = new Node(7);
        // print();
        // mergeSort(head);
        // print();

        head = Zig_Zag();

        print();

    }

}
