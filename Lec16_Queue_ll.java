
public class Lec16_Queue_ll {

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    static class Queue {

        Node rare = null;
        Node frount = null;

        boolean isEmpty() {
            return rare == null && frount == null;
        }

        void add(int n) {
            Node newNode = new Node(n);
            if (frount == null) {
                rare = frount = newNode;
                return;
            }
            rare.next = newNode;
            rare = newNode;
        }

        int remove() {
            if (isEmpty()) {
                System.out.println("empty");
                return -1;
            }
            int result = frount.data;
            if (rare == frount) {
                rare = frount = null;
            } else {

                frount = frount.next;
            }

            return result;

        }

        int peak() {
            return frount.data;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peak());
            q.remove();

        }
    }
}
