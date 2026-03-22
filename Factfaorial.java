/*
DECLARE N : INTEGER
DECLARE FACT  : INTEGER
SET FACT := 1
READ N 

FOR I : N TO 1 STEP -1
    FACT = FACT * I
END FOR

PRINT FACT
*/

import java.util.Scanner;

public class Factfaorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, fact = 1;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial = " + fact);

    }
}