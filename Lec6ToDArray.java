
import java.util.Scanner;

public class Lec6ToDArray {

    public static void main(String[] args) {

        int matrix[][] = new int[3][3];
        Scanner sc = new Scanner(System.in);
        int row = 3, col = 3;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.println("enter element at " + i + j);
                matrix[i][j] = sc.nextInt();

            }
        }
        int max = matrix[0][0];
        int min = matrix[0][0];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                max = Math.max(max, matrix[i][j]);
                min = Math.min(min, matrix[i][j]);
            }

        }
        System.out.println("Max is =" + max);
        System.out.println("min is =" + min);

        // for (int i = 0; i < row; i++) {
        //     for (int j = 0; j < col; j++) {
        //         System.out.print(matrix[i][j] + " ");
        //     }
        //     System.out.println();
        // }
    }
}
