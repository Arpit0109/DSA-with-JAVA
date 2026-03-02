
public class Lec14_LinkedList {

    public class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        Node NewNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = NewNode;
            return;

        }

        NewNode.next = head;
        head = NewNode;
    }

    public void addLast(int data) {
        Node NewNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = NewNode;
            return;

        }

        tail.next = NewNode;
        tail = NewNode;
    }

    public void add(int idx, int data) {

        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node NewNode = new Node(data);
        size++;

        Node temp = head;

        for (int i = 0; i < idx - 1; i++) {

            temp = temp.next;
        }

        NewNode.next = temp.next;
        temp.next = NewNode;

    }

    void remove_first() {

        if (size == 0) {
            System.out.println("empty ");
            return;

        } else if (size == 1) {
            head = tail = null;
            size--;
            return;
        }
        head = head.next;
        size--;

    }

    void remove_last() {

        if (size == 0) {
            System.out.println("empty ");
            return;

        } else if (size == 1) {
            head = tail = null;
            size--;
            return;
        }
        Node temp = head;
        int i = 0;
        while (i < size - 2) {

            temp = temp.next;
            i++;
        }
        temp.next = null;
        tail = temp;
        size--;

    }

    void remove_idx(int idx) {
        Node temp = head;
        Node curr = head.next;

        for (int i = 0; i < idx - 1; i++) {
            temp = temp.next;
            curr = curr.next;

        }
        temp.next = curr.next;
        size--;

    }

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);

        if (idx == -1) {
            return -1;
        }
        return idx + 1;
    }

    public int Recursion_search(int key) {

        return helper(head, key);
    }

    public void Reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;

    }

    public Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

        }

        return slow;
    }

    public boolean check_Palindrome() {
        if (head == null || head.next == null) {
            return true;
        }

        Node prev = null;
        Node mid = findMid(head);
        Node curr = mid;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev;
        Node left = head;

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;

    }

 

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

    public static void main(String[] args) {

        Lec14_LinkedList ll = new Lec14_LinkedList();

        // ll.Newnode = new Node(1);
        // ll.addFirst(2);
        // ll.addFirst(1);
        // ll.addLast(1);
        // ll.addLast(1);
        // ll.addLast(5);
        // ll.add(2, 3);
        // ll.print();
        // ll.remove_first();
        // ll.remove_last();
        // ll.remove_idx(2);
        // ll.print();
        // int val = ll.Recursion_search(3);
        // System.out.println(val);
        // ll.Reverse();
        // ll.print();
        // ll.addLast(1);
        // ll.addLast(2);
        // ll.addLast(2);
        // // ll.addLast(1);
        // ll.print();
        // System.out.println(ll.check_Palindrome());
        // Cycle loop detect 
    }
}
