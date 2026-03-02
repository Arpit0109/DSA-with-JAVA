
import java.util.ArrayList;
import java.util.Arrays;

public class Lec13_ArrayList_Q2PairSum {

    static boolean Pair_sum(ArrayList<Integer> list, int tar) {
        int lp = 0;
        int rp = list.size() - 1;

        while (lp < rp) {
            int sum = list.get(lp) + list.get(rp);

            if (sum == tar) {
                return true;
            }

            if (sum < tar) {
                lp++;
            } else {
                rp--;
            }
        }

        return false;
    }

    static boolean Pair_sum2(ArrayList<Integer> list, int tar) {

        int rp = 0, lp = 1;
        while (list.get(rp) < list.get(lp)) {
            rp++;
            lp++;
        }

        // while (lp != rp) {
        //     int sum = list.get(lp) + list.get(rp);
        //     if (sum == tar) {
        //         return true;
        //     }
        //     if (sum > tar) {
        //         rp--;
        //     } else {
        //         lp++;
        //     }
        //     if (rp < 0) {
        //         rp = list.size() - 1;
        //     }
        //     if (lp > list.size() - 1) {
        //         lp = 0;
        //     }
        // }
        while (lp != rp) {
            int sum = list.get(lp) + list.get(rp);

            if (sum == tar) {
                return true;
            }

            if (sum > tar) {
                rp = (list.size() + rp - 1) % list.size();
            } else {
                lp = (lp + 1) % list.size();
            }
        }

        return false;
    }

    static ArrayList<Integer> Lonely_num(ArrayList<Integer> list) {
        ArrayList<Integer> LonelyNum = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            boolean Lonely = true;
            int x = list.get(i);

            for (int j = 0; j < list.size(); j++) {

                if (i == j) {
                    continue;
                }

                if (list.get(j) == x || list.get(j) == x + 1 || list.get(j) == x - 1) {

                    Lonely = false;
                    break;
                }

            }
            if (Lonely) {
                LonelyNum.add(x);
            }

        }

        return LonelyNum;
    }

    public static void main(String[] args) {
        // ArrayList<Integer> List = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));

        // ArrayList<Integer> list = new ArrayList<>(Arrays.asList(11, 15, 6, 8, 9, 10));
        // System.out.println(Pair_sum2(list, 26));
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(1, 3, 5, 3));
        System.out.println(Lonely_num(nums));

    }
}
