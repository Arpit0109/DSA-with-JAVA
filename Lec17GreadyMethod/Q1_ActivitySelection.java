package Lec17GreadyMethod;

import java.util.Arrays;

public class Q1_ActivitySelection {

    static class ActivitySelection {

        int start;
        int end;
        char id;

        public ActivitySelection(int start, int end, char id) {
            this.start = start;
            this.end = end;
            this.id = id;
        }

    }

    static void Q1(ActivitySelection[] objs) {

        Arrays.sort(objs, (a, b) -> {
            return a.end - b.end;
        });

        ActivitySelection last = objs[0];
        System.out.println(last.id);
        for (int i = 1; i < objs.length; i++) {
            if (last.end <= objs[i].start) {
                last = objs[i];
                System.out.println(last.id);
            }
        }
    }

    public static void main(String[] args) {

        ActivitySelection[] objs = {
            new ActivitySelection(1, 2, 'a'),
            new ActivitySelection(3, 4, 'b'),
            new ActivitySelection(0, 6, 'c'),
            new ActivitySelection(5, 7, 'd'),
            new ActivitySelection(8, 9, 'e'),
            new ActivitySelection(5, 9, 'f')
        };

        Q1(objs);
    }

}
