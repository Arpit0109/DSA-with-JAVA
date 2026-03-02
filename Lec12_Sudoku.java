
public class Lec12_Sudoku {

    static boolean IsSafe(int board[][], int row, int col, int digit) {

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == digit) {
                return false;
            }

        }
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == digit) {
                return false;
            }

        }
        int sr = (row / 3) * 3, sc = (col / 3) * 3; // sr staring row ,starting col

        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (board[i][j] == digit) {
                    return false;
                }

            }
        }

        return true;
    }

    static boolean findSudoku(int board[][], int row, int col) {

        if (row == 9) {
            return true;
        }

        int nextRow = row, nextCol = col + 1;

        if (col + 1 == 9) {
            nextRow = row + 1;
            nextCol = 0;
        }
        if (board[row][col] != 0) {
            return findSudoku(board, nextRow, nextCol);
        }

        for (int digit = 1; digit <= 9; digit++) {

            if (IsSafe(board, row, col, digit)) {
                board[row][col] = digit;
                if (findSudoku(board, nextRow, nextCol)) {
                    return true;
                }
                board[row][col] = 0;

            }

        }
        return false;
    }

    static void PrintBoard(int board[][]) {
        System.out.println("--------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int sudoku[][] = {
            {0, 2, 0, 6, 0, 8, 0, 0, 0},
            {5, 8, 0, 0, 0, 9, 7, 0, 0},
            {0, 0, 0, 0, 4, 0, 0, 0, 0},
            {3, 7, 0, 0, 0, 0, 5, 0, 0},
            {6, 0, 0, 0, 0, 0, 0, 0, 4},
            {0, 0, 8, 0, 0, 0, 0, 1, 3},
            {0, 0, 0, 0, 2, 0, 0, 0, 0},
            {0, 0, 9, 8, 0, 0, 0, 3, 6},
            {0, 0, 0, 3, 0, 6, 0, 9, 0}
        };
        findSudoku(sudoku, 0, 0);
        PrintBoard(sudoku);
    }
}
