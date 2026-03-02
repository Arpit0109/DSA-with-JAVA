
import java.util.HashSet;

public class F4_count_Distent_ele {

    static void distent_ele(int[] arr) {

        HashSet<Integer> sets = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            // if (sets.contains(arr[i])) {
            //     sets.remove(arr[i]);
            // } else {
            //     sets.add(arr[i]);
            // }
            sets.add(arr[i]);

        }
        // int cnt = 0;
        // for (Integer set : sets) {
        //     System.out.println(set);
        // }

        System.out.println(sets.size());
    }


    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 5, 6, 7, 3, 4, 2, 1};

        distent_ele(nums);
    }
}
