
public class Lec11_QuickSort {

    static void QuickSort(int arr[], int si, int ei) {

        if (si >= ei) {
            return;
        }
        int piovtIdx = Partition(arr, si, ei);

        QuickSort(arr, si, piovtIdx - 1);
        QuickSort(arr, piovtIdx + 1, ei);
    }

    static int Partition(int arr[], int si, int ei) {
        int i = si - 1;
        int piovt = arr[ei];

        for (int j = si; j < ei; j++) {

            if (arr[j] < piovt) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = piovt;
        arr[ei] = temp;

        return i;
    }

    static int Roteted_Sprted_Array(int arr[], int target) {
        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[s] < arr[mid]) {
                if (arr[s] <= target && target < arr[mid]) {
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            } else {
                if (arr[mid] <= target && target < arr[e]) {
                    s = mid + 1;
                } else {
                    e = mid - 1;
                }
            }
        }

        return -1;
    }

    static int Roteted_Sorted_Array_recursion(int arr[], int tar, int s, int e) {

        if (s > e) {
            return -1;
        }
        int mid = s + (e - s) / 2;

        if (arr[mid] == tar) {
            return mid;
        }

        if (arr[s] <= arr[mid]) {
            if (arr[s] <= tar && tar <= arr[mid]) {
               return  Roteted_Sorted_Array_recursion(arr, tar, s, mid - 1);
            } else {
               return  Roteted_Sorted_Array_recursion(arr, tar, mid + 1, e);
            }

        } else {
            if (arr[mid] <= tar && tar <= arr[e]) {
               return  Roteted_Sorted_Array_recursion(arr, tar, mid + 1, e);
            } else {
               return  Roteted_Sorted_Array_recursion(arr, tar, s, mid - 1);

            }
        }
    }

    public static void main(String[] args) {

        // int arr[] = {5, 2, 1};
        // QuickSort(arr, 0, arr.length - 1);
        // System.out.println(Arrays.toString(arr));
        int arr2[] = {4, 5, 6, 7, 0, 1, 2};
        int key = 0;

        // System.out.println(Roteted_Sprted_Array(arr2, key));
        System.out.println(Roteted_Sorted_Array_recursion(arr2, key, 0, arr2.length - 1));
    }
}
