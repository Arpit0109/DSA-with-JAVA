
public class Q5_IndianCoins {

    static void minNoOffCOins(int[] arr, int value) {

        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            if (value == 0) {
                break;
            }
            if (value >= arr[i]) {
                value -= arr[i];
                System.out.print(arr[i] + " ");
                i--;
            }

        }

    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 5, 10, 20, 50, 100, 200, 500, 1000, 2000};

        minNoOffCOins(arr, 590);
    }
}
