
import java.util.HashMap;

public class F6_largest_sub_array {

    static int largest_sub_Array(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int len = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            } else {
                len = i - map.get(sum);
            }

        }
        return len;
    }

    static int Sub_array_K_sum(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);
        int ans = 0;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (map.containsKey(sum - k)) {
                ans += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return ans;

    }

    public static void main(String[] args) {

        // int[] arr = {15, -2, 2, -8, 1, 7, 10, 23};
        // int[] arr = {3, 4, 5};
        // System.out.println(largest_sub_Array(arr));
        int[] arr = {1, 1, 1};
        int k = 2;
        System.out.println(Sub_array_K_sum(arr, k));

    }
}
