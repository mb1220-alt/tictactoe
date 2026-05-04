//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

class UC9 {
    static char[] board = new char[10];

    public static void initializeBoard() {
        for(int var0 = 1; var0 <= 9; ++var0) {
            board[var0] = ' ';
        }

    }

    public static boolean checkWin(char var0) {
        if (board[1] == var0 && board[2] == var0 && board[3] == var0) {
            return true;
        } else if (board[4] == var0 && board[5] == var0 && board[6] == var0) {
            return true;
        } else if (board[7] == var0 && board[8] == var0 && board[9] == var0) {
            return true;
        } else if (board[1] == var0 && board[4] == var0 && board[7] == var0) {
            return true;
        } else if (board[2] == var0 && board[5] == var0 && board[8] == var0) {
            return true;
        } else if (board[3] == var0 && board[6] == var0 && board[9] == var0) {
            return true;
        } else if (board[1] == var0 && board[5] == var0 && board[9] == var0) {
            return true;
        } else {
            return board[3] == var0 && board[5] == var0 && board[7] == var0;
        }
    }

    public static void showBoard() {
        char var10001 = board[1];
        System.out.println(var10001 + " | " + board[2] + " | " + board[3]);
        System.out.println("--+---+--");
        var10001 = board[4];
        System.out.println(var10001 + " | " + board[5] + " | " + board[6]);
        System.out.println("--+---+--");
        var10001 = board[7];
        System.out.println(var10001 + " | " + board[8] + " | " + board[9]);
    }

    public static void main(String[] var0) {
        initializeBoard();
        board[1] = 'X';
        board[2] = 'X';
        board[3] = 'X';
        showBoard();
        if (checkWin('X')) {
            System.out.println("X wins!");
        } else {
            System.out.println("No winner yet.");
        }

    }
}