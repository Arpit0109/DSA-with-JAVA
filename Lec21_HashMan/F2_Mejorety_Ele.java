
import java.util.HashMap;
import java.util.Set;

public class F2_Mejorety_Ele {

    static void majorityEle(int[] arr) {
        int size = (arr.length) / 3;

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (hm.containsValue(arr[i])) {
                hm.put(arr[i], hm.get(arr[i]) + 1);
            } else {
                hm.put(arr[i], 1);

            }
        }

        Set<Integer> keys = hm.keySet();

        for (Integer key : keys) {
            // System.out.println("key = " + key + "," + " value = " + hm.get(key));

            if (hm.get(key) > size) {
                System.out.print(key + " ");
            }

        }

    }

    public static void main(String[] args) {

        int nums[] = {1, 3, 2, 5, 1, 3, 1, 5, 1, 1};

        majorityEle(nums);

    }
}
