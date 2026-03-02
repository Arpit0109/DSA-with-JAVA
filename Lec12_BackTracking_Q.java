
public class Lec12_BackTracking_Q {

    static boolean IsSafe(int maze[][], int row, int col) {
        return (row >= 0 && col >= 0 && row < maze.length
                && col < maze[0].length && maze[row][col] == 1);
    }

    static void Rate_in_Maze(int maze[][], int row, int col) {

        if (row == maze.length - 1 && col == maze[0].length - 1) {
            maze[row][col] = -1;
            PrintBoard(maze);
            return;
        }

        maze[row][col] = -1;

        if (IsSafe(maze, row + 1, col)) {
            Rate_in_Maze(maze, row + 1, col);
        }
        if (IsSafe(maze, row, col + 1)) {
            Rate_in_Maze(maze, row, col + 1);
        }
        if (IsSafe(maze, row - 1, col)) {
            Rate_in_Maze(maze, row - 1, col);
        }
        if (IsSafe(maze, row, col - 1)) {
            Rate_in_Maze(maze, row, col - 1);
        }
        maze[row][col] = 1;

    }

    static boolean Knight_Tour(int board[][], int row, int col, int digit) {

        board[row][col] = digit;
        if (digit == 64) {
            PrintBoard(board);
            return true;
        }

        if (Is_Safe_Knight(board, row + 2, col + 1)) {
            if (Knight_Tour(board, row + 2, col + 1, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row + 1, col + 2)) {
            if (Knight_Tour(board, row + 1, col + 2, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row + 2, col - 1)) {
            if (Knight_Tour(board, row + 2, col - 1, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row - 1, col + 2)) {
            if (Knight_Tour(board, row - 1, col + 2, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row - 2, col + 1)) {
            if (Knight_Tour(board, row - 2, col + 1, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row - 2, col - 1)) {
            if (Knight_Tour(board, row - 2, col - 1, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row + 1, col - 2)) {
            if (Knight_Tour(board, row + 1, col - 2, digit + 1)) {
                return true;
            }
        }
        if (Is_Safe_Knight(board, row - 1, col - 2)) {
            if (Knight_Tour(board, row - 1, col - 2, digit + 1)) {
                return true;
            }
        }
        board[row][col] = 0;

        return false;

        //  int rd[] = {2, 1, 2, -1, -2, -2, 1, -1,};
        // int cd[] = {1, 2, -1, 2, 1, -1, -2, -2};
        // for (int i = 0; i < board.length; i++) {
        //     if (Is_Safe_Knight(board, rd[i], cd[i])) {
        //         if (Knight_Tour(board, rd[i], cd[i], digit + 1))
        //         {
        //             return true;
        //         }
        //     }
        // }
    }

    static boolean Is_Safe_Knight(int board[][], int row, int col) {
        return (row >= 0 && col >= 0 && row < board.length && col < board[0].length && board[row][col] == 0);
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

    static int ways = 0;

    public static void main(String[] args) {
        // int maze[][] = {
        //     {1, 0, 1, 0},
        //     {1, 0, 1, 1},
        //     {1, 1, 1, 1},
        //     {1, 0, 1, 1}};

        // Rate_in_Maze(maze, 0, 0);
        // System.out.println(ways);
        int maze[][] = new int[8][8];

        Knight_Tour(maze, 0, 0, 1);

    }
}
