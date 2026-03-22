/*
DECLARE A : ARRAY [0:4] OF INTEGER
FOR I := 0 TO 4
    READ A[I]
END FOR

FOR I := 0 TO 4
    PRINT A[I]
END FOR
 */

import java.util.Scanner;

public class ArrayExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] A = new int[5];
        for (int i = 0; i < 5; i++) {
            A[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.println(A[i]);
        }


    }
}