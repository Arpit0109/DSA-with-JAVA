
public class First {

    public static void mergeSort(int arr[], int s, int e) {

        if (s >= e) {
            return;
        }
        int mid = s + (e - s) / 2;

        mergeSort(arr, s, mid);
        mergeSort(arr, mid + 1, e);

        merge(arr, s, mid, e);
    }

    public static int[] merge(int arr[], int s, int mid, int e) {
        int i = s;
        int j = mid + 1;
        int k = 0;
        int newarr[] = new int[e - s + 1];

        while (i <= mid && j <= e) {
            if (arr[i] < arr[j]) {
                newarr[k] = arr[i];
                i++;

            } else {
                newarr[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            newarr[k] = arr[i];
            i++;
            k++;
        }
        while (j <= e) {
            newarr[k] = arr[j];
            j++;
            k++;
        }

        for (k = 0, i = s; k < newarr.length; k++, i++) {
            arr[i] = newarr[k];

        }
        return arr;
    }

    public static int fbi(int n) {
        if (n == 1 || n == 0) {
            return n;
        }

        return fbi(n - 1) + fbi(n - 2);
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 1};
        mergeSort(arr, 0, arr.length - 1);

        // System.out.println(Arrays.toString(arr));
        System.out.println(fbi(6));
    }
}
