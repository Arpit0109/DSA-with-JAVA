
import java.util.Stack;

public class Lec16_Queue_using2Stack {

    static class Queue {

        Stack<Integer> s = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        boolean isEmpty() {
            return s.isEmpty();
        }

        void add(int n) {

            if (s.isEmpty()) {
                s.push(n);
                return;
            } else {
                while (!s.isEmpty()) {
                    s2.push(s.peek());
                    s.pop();
                }
            }

            s.push(n);
            while (!s2.isEmpty()) {
                s.push(s2.peek());
                s2.pop();
            }

        }

        int remove() {
            int top = s.pop();
            return top;
        }

        int peak() {
            return s.peek();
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
