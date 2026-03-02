
public class Lec15_Stack {

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    static class Stack {

        Node top = null;

        boolean isEmpty() {
            return top == null;
        }

        void push(int data) {
            Node newNode = new Node(data);
            if (isEmpty()) {
                top = newNode;
                return;
            }

            newNode.next = top;
            top = newNode;
        }

        public int pop() {
            if (isEmpty()) {
                System.out.println("emopty");
                return -1;

            }
            // top.next = null;
            int data = top.data;
            top = top.next;
            return data;

        }

        int peak() {
            if (isEmpty()) {
                return -1;
            }
            return top.data;

        }

    }

    public static void main(String[] args) {

        Stack s = new Stack();
        s.push(3);
        s.push(2);
        s.push(1);

        while (!s.isEmpty()) {
            System.out.print(s.peak() + " ");
            s.pop();
        }
    }
}
