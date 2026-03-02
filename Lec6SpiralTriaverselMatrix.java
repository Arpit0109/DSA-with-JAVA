
public class Lec6SpiralTriaverselMatrix {

    public static void spiralTraversle(int arr[][]) {
        int top = 0;
        int btm = arr.length - 1;
        int left = 0;
        int right = arr[0].length - 1;

        while (top <= btm && left <= right) {
            for (int j = left; j <= right; j++) {
                System.out.print(arr[top][j] + " ");
            }
            top++;
            for (int j = top; j <= btm; j++) {
                System.out.print(arr[j][right] + " ");
            }
            right--;

            for (int j = right; j >= left; j--) {
                System.out.print(arr[btm][j] + " ");

            }
            btm--;

            for (int j = btm; j >= top; j--) {
                System.out.print(arr[j][left] + " ");
            }
            left++;
        }

    }

    public static void diagonalSum(int arr[][]) {
        int row = arr.length - 1;
        int col = arr[0].length - 1;
        int ld = 0;
        int rd = 0;

        // for (int i = 0; i <= row; i++) {
        //     for (int j = 0; j <= col; j++) {
        //         if (i == j) {
        //             ld += arr[i][j];
        //         } else if (i + j == row) {
        //             rd += arr[i][j];
        //         }
        //     }
        // }
        for (int i = 0; i < arr.length; i++) {
            ld += arr[i][i];
            if (i != arr.length - 1 - i) {
                rd += arr[i][arr.length - 1 - i];
            }
        }
        System.out.println("sum of ld and rd is " + (ld + rd));
    }

    public static void SearchSorted(int arr[][], int key) {

        for (int i = 0; i < arr.length; i++) {
            int start = 0;
            int end = arr.length - 1;
            while (start <= end) {

                int mid = (start + end) / 2;
                // System.out.println(arr[i][mid] == key);
                if (arr[i][mid] == key) {
                    System.out.println(key);
                    return;
                } else if (arr[i][mid] > key) {
                    end = mid - 1;
                } else if (arr[i][mid] < key) {
                    start = mid + 1;
                }
            }
        }
        System.out.println("key not found");

    }

    public static void staircase(int arr[][], int key) {
        int row = 0, col = arr[0].length - 1;
        while (row < arr.length && col >= 0) {
            if (arr[row][col] == key) {
                System.out.println(key);
                return;
            } else if (arr[row][col] > key) {
                col--;
            } else if (arr[row][col] < key) {
                row++;
            }
        }
        System.out.println("key not found");
    }

    public static void transpose(int arr[][]) {

        int newarr[][] = new int[arr[0].length][arr.length];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {

                newarr[j][i] = arr[i][j];

            }
        }
        for (int i = 0; i < newarr.length; i++) {
            for (int j = 0; j < newarr[0].length; j++) {

                System.out.print(newarr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // int matrix[][] = {
        //     {1, 2, 3, 4,6},
        //     {5, 6, 7, 8},
        //     {9, 10, 11, 12},
        //     {13, 14, 15, 16},};
        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50},};
            
        // int matrix[][] = {
        //     {10, 20, 30, 40},
        //     {15, 25, 35, 45},};

        // spiralTraversle(matrix);
        // diagonalSum(matrix);
        // SearchSorted(matrix, 32);
        // staircase(matrix, 31);
        // transpose(matrix);
    }
}
