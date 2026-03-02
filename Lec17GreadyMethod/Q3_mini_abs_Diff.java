
import java.util.Arrays;

public class Q3_mini_abs_Diff {

    static void AbsDiff(int a[], int b[]) {
        Arrays.sort(a);
        Arrays.sort(b);

        int minDiff = 0;
        for (int i = 0; i < b.length; i++) {

            minDiff += Math.abs(a[i] - b[i]);

        }

        System.out.println(minDiff);
    }

    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {2, 1, 3};

        AbsDiff(a, b);
    }
}
