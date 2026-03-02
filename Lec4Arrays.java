
public class Lec4Arrays {

    public static void LinnerSearch(int arr[], int n) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == n) {
                System.out.println("Number found at index " + i);
                return;
            }
        }
        System.out.println("number not found");

    }

    public static int LargestEle(int arr[]) {

        int large = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > large) {
                large = arr[i];
            }
        }
        return large;
    }

    public static void main(String[] args) {

        int arr[] = {2, 3, 125, 1, 52, 7, 12};

        // LinnerSearch(arr, 112);
        System.out.println(LargestEle(arr));

    }
}
