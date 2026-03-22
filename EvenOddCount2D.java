/*
DECLARE A[3][3] : INTEGER
DECLARE I, J : INTEGER
DECLARE EVEN, ODD : INTEGER

SET EVEN = 0
SET ODD = 0

FOR I = 0 TO 2
    FOR J = 0 TO 2
        READ A[I][J]
    END FOR
END FOR

FOR I = 0 TO 2
    FOR J = 0 TO 2
        IF A[I][J] % 2 = 0 THEN
            EVEN = EVEN + 1
        ELSE
            ODD = ODD + 1
        END IF
    END FOR
END FOR

PRINT EVEN
PRINT ODD

*/

import java.util.Scanner;

public class EvenOddCount2D {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] A = new int[3][3];
        int even = 0, odd = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (A[i][j] % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
        }

        System.out.println("Even count = " + even);
        System.out.println("Odd count = " + odd);

        sc.close();
    }
}