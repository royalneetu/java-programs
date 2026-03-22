/*
DECLARE A[3][3] : INTEGER
DECLARE I, J : INTEGER

FOR I = 0 TO 2
    FOR J = 0 TO 2
        READ A[I][J]
    END FOR
END FOR

FOR I = 0 TO 2
    FOR J = 0 TO 2
        PRINT A[I][J]
    END FOR
END FOR

STOP */

import java.util.Scanner;

public class TwoDArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] A = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}