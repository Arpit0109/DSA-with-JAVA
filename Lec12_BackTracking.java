
import java.util.Arrays;

public class Lec12_BackTracking {

    static void Change_Array(int arr[], int i, int val) {
        if (i == arr.length) {
            System.out.println(Arrays.toString(arr));
            return;
        }

        arr[i] = val;

        Change_Array(arr, i + 1, val + 1);
        arr[i] -= 2;

    }

    static void subSet(String str, String NewString, int i) {
        if (i == str.length()) {
            System.out.println(NewString);
            return;
        }

        subSet(str, NewString + str.charAt(i), i + 1);
        subSet(str, NewString, i + 1);
    }

    // static void subSet(String str, StringBuilder NewString, int i) {
    //     if (i == str.length()) {
    //         System.out.println(NewString);
    //         return;
    //     }
    //     subSet(str, NewString.append(str.charAt(i)), i + 1);
    //     NewString.deleteCharAt(NewString.length() - 1);
    //     subSet(str, NewString, i + 1);
    // }
    static void Permutation(String str, String ans) {

        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String newsteStr = str.substring(0, i) + str.substring(i + 1);

            Permutation(newsteStr, ans + ch);

        }

    }

    public static void main(String[] args) {

        int arr[] = new int[5];

        // Change_Array(arr, 0, 1);
        // System.out.println(Arrays.toString(arr));
        // subSet("abc", "", 0);
        Permutation("abc", "");
    }
}
