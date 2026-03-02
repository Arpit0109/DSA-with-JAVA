
public class Lec5SortingTechnique {

    public static void bubbleSort(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    swap(arr, j, j + 1);
                    // int temp = arr[j];
                    // arr[j] = arr[j + 1];
                    // arr[j + 1] = temp;

                }
            }

        }

    }

    public static void SelectionSort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int minpos = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[minpos] > arr[j]) {
                    minpos = j;
                }
            }
            swap(arr, minpos, i);

        }
    }

    public static void insertion(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = i + 1; j > 0; j--) {

                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);

                } else {
                    break;
                }

            }

            // int curr = arr[i];
            // int prev = i - 1;
            // while (prev >= 0 && arr[prev] > curr) {
            //     arr[prev + 1] = arr[prev];
            //     prev--;
            // }
            // arr[prev + 1] = curr;
        }
    }

    public static void counting(int arr[]) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        int freq[] = new int[max + 1];
        for (int i = 0; i < arr.length; i++) {

            freq[arr[i]]++;

        }
        int i = 0;
        int j = 0;
        while (i < freq.length) {
            if (freq[i] > 0) {

                arr[j] = i;
                j++;
                freq[i]--;

            } else {
                i++;
            }

        }

    }

    public static void PrintArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void swap(int arr[], int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 3, 1, 2, 1};

        // bubbleSort(arr);
        // SelectionSort(arr);
        // insertion(arr);
        // Arrays.sort(arr);
        counting(arr);
        PrintArr(arr);
    }
}
