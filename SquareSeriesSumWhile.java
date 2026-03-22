/*
DECLARE N : INTEGER
DECLARE I : INTEGER
DECLARE SUM : INTEGER

SET SUM = 0
READ N

WHILE I <N
    SUM = SUM + (I * I)
    I = I + 1
END WHILE

PRINT SUM

 */

import java.util.Scanner;

public class SquareSeriesSumWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, I = 1, SUM = 0;

        System.out.print("Enter value of N: ");
        N = sc.nextInt();

        while (I <= N) {
            SUM = SUM + (I * I);
            I = I + 1;
        }

        System.out.println("Sum = " + SUM);

    }
}