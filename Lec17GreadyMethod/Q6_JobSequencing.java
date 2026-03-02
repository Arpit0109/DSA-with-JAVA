
import java.util.Arrays;
import java.util.PriorityQueue;

public class Q6_JobSequencing {

    static class Job {

        char id;
        int deadLine;
        int profit;

        public Job(char id, int deadLine, int profit) {
            this.id = id;
            this.deadLine = deadLine;
            this.profit = profit;
        }

    }

    static void JobSequencing(Job jobs[]) {

        Arrays.sort(jobs, (a, b) -> {
            return b.profit - a.profit;
        });

        int MaxDeadLine = 0;
        for (int i = 0; i < jobs.length; i++) {
            MaxDeadLine = Math.max(MaxDeadLine, jobs[i].deadLine);
        }

        boolean slots[] = new boolean[MaxDeadLine + 1];
        char result[] = new char[MaxDeadLine + 1];

        int MaxProfit = 0;

        for (int i = 0; i < jobs.length; i++) {

            for (int j = jobs[i].deadLine; j > 0; j--) {
                if (!slots[j]) {
                    slots[j] = true;
                    MaxProfit += jobs[i].profit;
                    result[j] = jobs[i].id;
                    break;
                }
            }

        }
        System.out.println(MaxProfit);

        for (int i = 0; i <= MaxDeadLine; i++) {

            if (slots[i]) {
                System.out.print(result[i] + " ");
            }

        }
    }

    static void JobSequencing_usingQ(Job jobs[]) {
        Arrays.sort(jobs, (a, b) -> a.deadLine - b.deadLine);

        PriorityQueue<Job> pq = new PriorityQueue<>((a, b) -> a.profit - b.profit);
        for (int i = 0; i < jobs.length; i++) {
            pq.add(jobs[i]);
            if (pq.size() > jobs[i].deadLine) {
                pq.remove();
            }
        }
        for (Job job : pq) {
            System.out.print(job.id + " ");
        }

    }

    public static void main(String[] args) {

        Job jobs[] = {
            new Job('a', 4, 20),
            new Job('b', 1, 10),
            new Job('c', 1, 40),
            new Job('d', 1, 30),};

        // JobSequencing(jobs);
        JobSequencing_usingQ(jobs);

    }
}
