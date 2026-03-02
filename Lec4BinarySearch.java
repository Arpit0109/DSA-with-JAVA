
public class Lec4BinarySearch {

    public static int Binary_search(int arr[], int key) {

        int start = 0;
        int last = arr.length - 1;
        int mid = (start + last) / 2;

        while (start <= last) {
            mid = (start + last) / 2;

            if (arr[mid] == key) {
                return key;
            } else if (arr[mid] > key) {
                last = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;

    }

    public static void ReveryArr(int arr[]) {
        for (int i = 0; i < arr.length / 2; i++) {

            int temp = arr[i];

            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - 1 - i] = temp;

        }
    }

    public static void pairs(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {

                System.out.print("(" + arr[i] + " " + arr[j] + ") ,");

            }
            System.out.println();
        }
    }

    public static void subArray(int arr[]) {

        int sum = 0;
        int max = 0;
        for (int i = 0; i <= arr.length - 1; i++) {

            for (int j = i; j <= arr.length - 1; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print("[ " + arr[k] + " ] ,");
                    sum += arr[k];
                }
                System.out.println("Sum is " + sum);
                if (sum >= max) {
                    max = sum;
                }

                sum = 0;
                System.out.println();

            }
            System.out.println();
        }
        System.out.println("max value is " + max);

    }

    public static void prefix(int arr[]) {
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {

            prefix[i] = arr[i] + prefix[i - 1];
        }
        for (int i = 0; i < prefix.length; i++) {
            System.out.print(prefix[i] + " ");
        }
    }

    public static void MaxsubArray(int arr[]) {

        int sum = 0;
        int max = 0;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int l = 1; l < prefix.length; l++) {
            prefix[l] = arr[l] + prefix[l - 1];
        }
        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {
                sum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];

                if (sum >= max) {
                    max = sum;
                }

                sum = 0;

            }
        }
        System.out.println("max value is " + max);

    }

    public static void MaxsubArray2(int arr[]) {
        int Cs = 0;
        int Ms = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {

            Cs += arr[i];
            if (Cs < 0) {
                Cs = 0;
            }
            Ms = Math.max(Cs, Ms);

        }
        int cnt = 0;
        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < 0) {
                cnt++;
            }
            min = Math.min(arr[i], min);

        }
        if (cnt == arr.length) {
            System.out.println(min);
        }
        System.out.println(Ms);
    }

    public static void main(String[] args) {
        // int arr[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        int arr[] = {-1, -2, -3, -4};
        // System.out.println(Binary_search(arr, 2));

        // ReveryArr(arr);
        // pairs(arr);
        // subArray(arr);
        // prefix(arr);
        // MaxsubArray(arr);
        MaxsubArray2(arr);

    }
}
