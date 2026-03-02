
public class Lec12_GridWay {

    static void GridWay(int row, int col, int n, int m) {

        if (row == n - 1 && col == m - 1) {
            wasys++;
            return;
        }
        if (row < n - 1) {
            GridWay(row + 1, col, n, m);
        }
        if (col < m - 1) {
            GridWay(row, col + 1, n, m);

        }

    }

    static void PrintBoard(char board[][]) {
        System.out.println("--------------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    static int wasys = 0;

    public static void main(String[] args) {
        int n = 3, m = 3;

        GridWay(0, 0, n, m);

        System.out.println("total wasys are " + wasys);
    }
}
