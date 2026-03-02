
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class F2Q {

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    static void KthEle(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {

            pq.add(arr[i]);

            if (!pq.isEmpty() && pq.size() > k) {
                pq.remove();
            }

            if (pq.size() <= k - 1) {
                System.out.print("_" + " ");
            } else {
                System.out.print(pq.peek() + " ");
            }

        }
    }

    static int minToFillNSlots(int[] arr, int N) {

        int minTime = 0;
        boolean slots[] = new boolean[N + 1];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < arr.length; i++) {
            q.add(arr[i]);
            slots[arr[i]] = true;
        }

        while (!q.isEmpty()) {
            int size = q.size();
            boolean Istrue = false;

            for (int i = 0; i < size; i++) {
                int curr = q.poll();

                if (curr > 1 && !slots[curr - 1]) {
                    slots[curr - 1] = true;
                    q.add(curr - 1);
                    Istrue = true;
                }
                if (curr < N && !slots[curr + 1]) {
                    slots[curr + 1] = true;
                    q.add(curr + 1);
                    Istrue = true;
                }

            }

            if (Istrue) {
                minTime++;
            }

        }
        return minTime;

    }

    static Node merge(Node head1, Node head2) {

        Node newNode = new Node(-1);
        Node tail = newNode;
        while (head1 != null && head2 != null) {

            if (head1.data < head2.data) {
                tail.next = head1;
                head1 = head1.next;
            } else {
                tail.next = head2;
                head2 = head2.next;

            }
            tail = tail.next;
        }
        while (head1 != null) {
            tail.next = head1;
            head1 = head1.next;
            tail = tail.next;

        }
        while (head2 != null) {
            tail.next = head2;
            head2 = head2.next;
            tail = tail.next;

        }

        return newNode.next;
    }

    static Node mergeKSortedList(Node[] arr) {

        Node curr = arr[0];

        for (int i = 1; i < arr.length; i++) {

            curr = merge(curr, arr[i]);

        }
        return curr;
    }

    public static void main(String[] args) {
        // int stream[] = {10, 20, 11, 70, 50, 40, 100, 5};

        // KthEle(stream, 3);
        // int arr[] = {2, 6};
        // System.out.println(minToFillNSlots(arr, 6));
        Node head1 = new Node(1);
        head1.next = new Node(3);
        head1.next.next = new Node(7);

        Node head2 = new Node(2);
        head2.next = new Node(4);
        head2.next.next = new Node(8);

        Node head3 = new Node(9);
        head3.next = new Node(10);
        head3.next.next = new Node(11);

        Node arr[] = {head1, head2, head3};

        Node curr = mergeKSortedList(arr);

        System.out.println(curr.data);

        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }

    }
}
