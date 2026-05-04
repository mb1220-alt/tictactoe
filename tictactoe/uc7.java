//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.util.Random;

class UC7 {
    static char[] board = new char[10];

    public static void initializeBoard() {
        for(int var0 = 1; var0 <= 9; ++var0) {
            board[var0] = ' ';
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

    public static boolean placeMove(int var0, char var1) {
        if (var0 >= 1 && var0 <= 9 && board[var0] == ' ') {
            board[var0] = var1;
            return true;
        } else {
            return false;
        }
    }

    public static void computerMove(char var0) {
        Random var1 = new Random();

        int var2;
        do {
            var2 = var1.nextInt(9) + 1;
        } while(!placeMove(var2, var0));

        System.out.println("Computer placed at position: " + var2);
    }

    public static void main(String[] var0) {
        initializeBoard();
        showBoard();
        char var1 = 'O';
        computerMove(var1);
        showBoard();
    }
}