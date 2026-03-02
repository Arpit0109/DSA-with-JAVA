
public class Lec12_Nqueen {

    static boolean IsSafe(char board[][], int row, int col) {

        for (int i = row - 1; i >= 0; i--) {

            if (board[i][col] == 'Q') {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    static void nQueen(char board[][], int row) {

        if (row == board.length) {
            // PrintBoard(board);
            cnt++;
            return;
        }
        for (int i = 0; i < board.length; i++) {
            if (IsSafe(board, row, i)) {
                board[row][i] = 'Q';
                nQueen(board, row + 1);
                board[row][i] = '.';
            }
        }

        //  for only one solution 
        // if (row == board.length) {
        //     PrintBoard(board);
        //     cnt++;
        //     return true;
        // }
        // for (int i = 0; i < board.length; i++) {
        //     if (IsSafe(board, row, i)) {
        //         board[row][i] = 'Q';
        //         if (nQueen(board, row + 1)) {
        //             return true;
        //         }
        //         board[row][i] = '.';
        //     }

        // }
        // return false;
    }

    static void PrintBoard(char board[][]) {
        System.out.println("--------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int cnt = 0;

    public static void main(String[] args) {

        int n = 5;

        char board[][] = new char[n][n];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = '.';
            }
        }

        nQueen(board, 0);
        System.out.println("TOtal wasys to solve n queen " + cnt);

    }
}
