/*
DECLARE N : INTEGER
DECLARE TEMP : INTEGER
DECLARE REM : INTEGER
DECLARE REV : INTEGER

SET REV = 0
READ N
TEMP = N
WHILE N > 0
    REM = N % 10
    REV = REV * 10 + REM
    N = N / 10
END WHILE

IF TEMP = REV THEN
    PRINT "PALINDROME NUMBER"
ELSE
    PRINT "NOT PALINDROME NUMBER"
END IF
 */

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, TEMP, REM, REV = 0;

        System.out.print("Enter a number: ");
        N = sc.nextInt();

        TEMP = N;

        while (N > 0) {
            REM = N % 10;
            REV = REV * 10 + REM;
            N = N / 10;
        }

        if (TEMP == REV) {
            System.out.println("PALINDROME NUMBER");
        } else {
            System.out.println("NOT PALINDROME NUMBER");
        }

    }
}