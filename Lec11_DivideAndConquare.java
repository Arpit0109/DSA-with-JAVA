
import java.util.Arrays;

public class Lec11_DivideAndConquare {

    static void merge(int arr[], int s, int mid, int e) {
        // int i = 0;
        // int j = 0;
        // int k = 0;
        // int[] temp = new int[left.length + right.length];

        // while (i < left.length && j < right.length) {
        //     if (left[i] < right[j]) {
        //         temp[k] = left[i];
        //         k++;
        //         i++;
        //     } else {
        //         temp[k] = right[j];
        //         k++;
        //         j++;
        //     }
        // }
        // while (i <= left.length - 1) {
        //     temp[k] = left[i];
        //     i++;
        //     k++;
        // }
        // while (j <= right.length - 1) {
        //     temp[k] = right[j];
        //     j++;
        //     k++;
        // }
        // return temp;
        int temp[] = new int[e - s + 1];

        int i = s;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= e) {

            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;

        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }
        while (j <= e) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (k = 0, i = s; k < temp.length; k++, i++) {
            arr[i] = temp[k];

        }

    }

    public static void mergeSort(int arr[], int s, int e) {

        // if (arr.length == 1) {
        //     return arr;
        // }
        // int mid = arr.length / 2;
        // int left[] = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        // int right[] = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
        // return merge(left, right);
        if (s >= e) {

            return;
        }

        int mid = s + (e - s) / 2;

        mergeSort(arr, s, mid);
        mergeSort(arr, mid + 1, e);

        merge(arr, s, mid, e);
    }

    public static void main(String[] args) {
        int arr[] = {5, 2, 1, 7, 8, 4};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
