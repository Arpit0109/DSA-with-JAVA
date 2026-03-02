
public class Lec4TrappingRainWater {

    public static void trappingWater(int arr[]) {

        int wl = 0;
        int tp = 0;
        int v = 0;

        int left_max[] = new int[arr.length];
        left_max[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {

            left_max[i] = Math.max(arr[i], left_max[i - 1]);

            // if (left_max[i - 1] > arr[i]) {
            //     left_max[i] = left_max[i - 1];
            // } else {
            //     left_max[i] = arr[i];
            // }
        }

        int right_max[] = new int[arr.length];
        right_max[arr.length - 1] = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            if (right_max[i + 1] > arr[i]) {
                right_max[i] = right_max[i + 1];
            } else {
                right_max[i] = arr[i];
            }

        }

        for (int i = 0; i < arr.length; i++) {

            wl = Math.min(left_max[i], right_max[i]);
            tp = wl - arr[i];
            v += tp;
        }

        System.out.println("total volume " + v);

    }

    public static void main(String[] args) {
        int arr[] = {4, 2, 0, 6, 3, 2, 5};

        trappingWater(arr);
    }
}
