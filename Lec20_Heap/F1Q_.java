
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class F1Q_ {

    static class car {

        char n;
        int x;
        int y;

        public car(char n, int x, int y) {
            this.n = n;
            this.x = x;
            this.y = y;
        }

    }

    static class A {

        char n;
        int dist;

        public A(char n, int dist) {
            this.n = n;
            this.dist = dist;
        }

    }

    static void nearByCar(car[] cars, int k) {
        PriorityQueue<A> pq = new PriorityQueue<>((a, b) -> a.dist - b.dist);
        for (int i = 0; i < cars.length; i++) {

            int dist = Math.abs(cars[i].x * cars[i].x) + Math.abs(cars[i].y * cars[i].y);

            pq.add(new A(cars[i].n, dist));

        }

        for (int i = 0; i < k; i++) {
            System.out.println(pq.peek().n);
            pq.remove();

        }
    }

    static int connetNrope(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {
            pq.add(arr[i]);

        }
        int maxSum = 0;
        int sum = 0;

        while (!pq.isEmpty()) {
            sum = pq.remove() + pq.remove();
            maxSum += sum;
            if (pq.isEmpty()) {
                break;
            }
            pq.add(sum);
        }

        return maxSum;
    }

    static void slidingWindo(int[] arr, int k) {
        Deque<Integer> dq = new LinkedList<>();
        int max = 0;
        for (int i = 0; i < arr.length; i++) {

            if (!dq.isEmpty() && dq.getFirst() == i - k) {
                dq.removeFirst();
            }

            while (!dq.isEmpty() && arr[i] > arr[dq.getFirst()]) {
                dq.removeFirst();
            }

            dq.addLast(i);

            if (i >= k - 1) {
                System.out.print(arr[dq.getFirst()] + " ");
            }

        }
    }

    public static void main(String[] args) {

        // car[] cars
        //         = {
        //             new car('a', 3, 3),
        //             new car('b', 5, -1),
        //             new car('c', -2, 4)
        //         };
        // // System.out.println(nearByCar(cars));
        // nearByCar(cars, 2);
        // int arr[] = {4, 3, 2, 6};
        // System.out.println(connetNrope(arr));
        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};

        slidingWindo(arr, 3);

    }
}
