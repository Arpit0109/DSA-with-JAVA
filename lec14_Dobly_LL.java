
public class lec14_Dobly_LL {

    class Node {

        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }

    }
    static Node head;
    static Node tail;

    void addFirst(int data) {

        Node newnNode = new Node(data);
        if (head == null) {
            head = tail = newnNode;
            return;
        }
        newnNode.next = head;
        head.prev = newnNode;
        head = newnNode;

    }

    void addLast(int data) {
        Node newnNode = new Node(data);
        if (head == null) {
            head = tail = newnNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newnNode;
        newnNode.prev = temp;
        newnNode.next = null;
        tail = newnNode;

    }

    void removeFirst() {
        if (head == null) {
            System.out.println("empty");
            return;

        } else if (head.next == null) {
            head = tail = null;
            return;
        }

        head = head.next;
        head.prev = null;
    }

    void removeLast() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = tail = null;
            return;
        }
        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;

    }

    void reverse() {
        Node curr = head;
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
         
        head = prev;

    }

    void print() {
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

        lec14_Dobly_LL dll = new lec14_Dobly_LL();

        dll.addFirst(2);
        dll.addFirst(1);
        dll.addLast(3);

        dll.print();
        dll.reverse();
        dll.print();

    }
}
