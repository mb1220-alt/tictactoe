//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.util.Random;
import java.util.Scanner;

class UC8 {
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

    public static boolean checkWin(char var0) {
        return board[1] == var0 && board[2] == var0 && board[3] == var0 || board[4] == var0 && board[5] == var0 && board[6] == var0 || board[7] == var0 && board[8] == var0 && board[9] == var0 || board[1] == var0 && board[4] == var0 && board[7] == var0 || board[2] == var0 && board[5] == var0 && board[8] == var0 || board[3] == var0 && board[6] == var0 && board[9] == var0 || board[1] == var0 && board[5] == var0 && board[9] == var0 || board[3] == var0 && board[5] == var0 && board[7] == var0;
    }

    public static boolean checkDraw() {
        for(int var0 = 1; var0 <= 9; ++var0) {
            if (board[var0] == ' ') {
                return false;
            }
        }

        return true;
    }

    public static void computerMove(char var0) {
        Random var1 = new Random();

        int var2;
        do {
            var2 = var1.nextInt(9) + 1;
        } while(!placeMove(var2, var0));

        System.out.println("Computer chose position: " + var2);
    }

    public static void main(String[] var0) {
        Scanner var1 = new Scanner(System.in);
        initializeBoard();
        int var2 = 88;
        boolean var3 = true;

        while(var3) {
            showBoard();
            if (var2 == 88) {
                System.out.print("Enter position (1-9): ");
                int var4 = var1.nextInt();
                if (!placeMove(var4, (char)var2)) {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }
            } else {
                computerMove((char)var2);
            }

            if (checkWin((char)var2)) {
                showBoard();
                if (var2 == 88) {
                    System.out.println("Player wins!");
                } else {
                    System.out.println("Computer wins!");
                }
                break;
            }

            if (checkDraw()) {
                showBoard();
                System.out.println("Game is a Draw!");
                break;
            }

            var2 = var2 == 88 ? 79 : 88;
        }

    }
}