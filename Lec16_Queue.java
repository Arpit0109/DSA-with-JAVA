
public class Lec16_Queue {

    static class Queue {

        int[] arr;
        int size;
        int rare;
        int frount;

        public Queue(int n) {
            arr = new int[n];
            this.size = n;
            rare = -1;
            frount = -1;
        }

        boolean isEmpty() {
            return rare == -1 && frount == -1;
        }

        boolean isFull() {
            return (rare + 1) % size == frount;
        }

        void add(int n) {
            if (isFull()) {
                System.out.println("full");
                return;
            }
            if (frount == -1) {
                frount = 0;
            }
            rare = (rare + 1) % size;
            arr[rare] = n;
        }

        int remove() {
            if (isEmpty()) {
                System.out.println("Empty");
                return -1;
            }
            int result = arr[frount];

            if (rare == frount) {
                rare = frount = -1;
            } else {
                frount = (frount + 1) % size;

            }

            return result;
        }

        int peak() {
            return arr[frount];
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue(3);

        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peak());
            q.remove();

        }
    }
}
