
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Lec16_Queue_Q {

    static void firstNonRepetingLetter(String str) {
        int[] arr = new int[26];
        Queue<Character> q = new LinkedList<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            q.add(ch);
            arr[ch - 'a']++;
            if (arr[ch - 'a'] <= 1) {
                System.out.println(q.peek());
            } else {
                while (arr[q.peek() - 'a'] > 1) {
                    q.remove();

                    if (q.isEmpty()) {
                        break;
                    }
                }
                if (q.isEmpty()) {
                    System.out.println(-1);

                } else {
                    System.out.println(q.peek());

                }
            }

        }
    }

    static Queue<Integer> interLeaveQ(Queue<Integer> q) {
        Queue<Integer> firstH = new LinkedList<>();
        Queue<Integer> secondH = new LinkedList<>();
        int n = q.size() / 2;

        for (int i = 0; i < n; i++) {
            firstH.add(q.remove());
        }
        for (int i = 0; i < n; i++) {
            secondH.add(q.remove());
        }
        q = new LinkedList<>();

        while (!firstH.isEmpty()) {
            q.add(firstH.remove());
            q.add(secondH.remove());

        }

        return q;
    }

    static void reverse(Queue<Integer> q) {
        if (q.isEmpty()) {
            return;
        }
        int data = q.remove();
        reverse(q);
        q.add(data);
    }

    static void GenBinaryNum(int n) {

        Queue<String> q = new LinkedList<>();
        q.add("1");
        for (int i = 0; i < n; i++) {
            String s1 = q.peek();
            q.remove();
            System.out.println(s1);
            String s2 = s1;
            q.add(s1 + "0");
            q.add(s2 + "1");

        }

    }

    static int Nrope(int[] arr) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int cost = 0;
        int totalCost = 0;
        for (int i = 0; i < arr.length; i++) {

            pq.add(arr[i]);

        }
        while (!pq.isEmpty()) {
            int s1 = pq.remove();
            if (pq.isEmpty()) {
                break;
            }
            int s2 = pq.remove();
            cost = s1 + s2;
            totalCost += cost;
            pq.add(cost);
        }

        return totalCost;
    }

    static class Job {

        char id;
        int deadLine;
        int profilt;

        public Job(char id, int deadLine, int profilt) {
            this.id = id;
            this.deadLine = deadLine;
            this.profilt = profilt;
        }

    }

    // Job Sequencing Problem
    static void jobSequencing(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profilt - a.profilt);

        int maxDeadLine = 0;

        for (int i = 0; i < jobs.length; i++) {
            maxDeadLine = Math.max(maxDeadLine, jobs[i].deadLine);
        }
        int maxProfit = 0;
        boolean slot[] = new boolean[maxDeadLine + 1];
        char result[] = new char[maxDeadLine + 1];

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < jobs.length; i++) {

            for (int j = jobs[i].deadLine; j > 0; j--) {

                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = jobs[i].id;
                    maxProfit += jobs[i].profilt;
                    break;
                }
            }

        }

        for (int i = 0; i <= maxDeadLine; i++) {

            if (slot[i]) {
                System.out.print(result[i] + " ");
            }

        }
        System.out.println();
        System.out.println(maxProfit);
    }

    static void jobSequencingQ(Job[] jobs) {

        Arrays.sort(jobs, (a, b) -> a.deadLine - b.deadLine);

        PriorityQueue<Job> pq = new PriorityQueue<>((a, b) -> a.profilt - b.profilt);

        for (int i = 0; i < jobs.length; i++) {

            pq.add(jobs[i]);

            if (pq.size() > jobs[i].deadLine) {
                pq.remove();
            }

        }

        int maxProfit = 0;

        for (Job job : pq) {
            System.out.print(job.id + " ");
            maxProfit += job.profilt;

        }

        System.out.println(maxProfit);

    }

    // Reversing the first K elements of a Queu
    static Queue<Integer> revKelm(Queue<Integer> q, int k) {
        Deque<Integer> dq = new LinkedList<>();

        for (int i = 0; i < k; i++) {
            dq.add(q.remove());
        }

        while (!dq.isEmpty()) {
            q.add(dq.removeLast());
        }

        for (int i = 0; i < q.size() - k; i++) {
            q.add(q.remove());
        }

        return q;
    }

    //Maximum of all subarrays of size k
// We have an array arr[] of size N and an integer K. Find the maximum for each and every
// contiguous subarray of size K
    static void maxofSub(int[] arr, int k) {

        Deque<Integer> dq = new LinkedList<>();
        for (int i = 0; i < arr.length; i++) {

            if (!dq.isEmpty() && dq.peek() == i - k) {
                dq.removeFirst();
            }

            while (!dq.isEmpty() && arr[dq.peek()] <= arr[i]) {
                dq.removeLast();
            }

            dq.addLast(i);

            if (i >= k - 1) {
                System.out.print(arr[dq.peekFirst()] + " ");
            }

        }

        // for (int i = 0; i < arr.length - k; i++) {
        //     int max = 0;
        //     for (int j = i; j <= k + i; j++) {
        //         max = Math.max(max, arr[j]);
        //     }
        //     System.out.print(max + " ");
        // }
    }

    public static void main(String[] args) {

        // String str = "aabccxb";
        // firstNonRepetingLetter(str);
        // Queue<Integer> q = new LinkedList<>();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // q.add(4);
        // System.out.println(interLeaveQ(q));
        // reverse(q);
        // System.out.println(q);
        // System.out.println(3 % 2);
        // GenBinaryNum(8);
        // int arr[] = {4, 3, 2, 6};
        // System.out.println(Nrope(arr));
        // Job[] jobs = {
        //     new Job('a', 4, 20),
        //     new Job('b', 1, 10),
        //     new Job('c', 1, 40),
        //     new Job('d', 1, 90),};
        // // jobSequencing(jobs);
        // jobSequencingQ(jobs);
        // Queue<Integer> q = new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100));
        // int k = 5;
        // System.out.println(revKelm(q, 5));
        int arr[] = {1, 2, 3, 1, 4, 5, 2, 3, 4};

        maxofSub(arr, 3);

    }
}
