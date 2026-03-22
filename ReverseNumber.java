/*
DECLARE N : INTEGER
DECLARE REM : INTEGER
DECLARE REV : INTEGER

SET REV = 0

READ N

WHILE N > 0
    REM = N % 10
    REV = REV * 10 + REM
    N = N / 10
END WHILE

PRINT REV */

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, REM, REV = 0;

        System.out.print("Enter a number: ");
        N = sc.nextInt();

        while (N > 0) {
            REM = N % 10;
            REV = REV * 10 + REM;
            N = N / 10;
        }

        System.out.println("Reverse Number = " + REV);

    }
}