/*
DECLARE A[5] : INTEGER
DECLARE I, MAX : INTEGER

FOR I = 0 TO 4
    READ A[I]
END FOR

MAX = A[0]

FOR I = 1 TO 4
    IF A[I] > MAX THEN
        MAX = A[I]
    END IF
END FOR

PRINT MAX
*/

import java.util.Scanner;

public class maxarray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] A = new int[5];

        for (int i = 0; i < 5; i++) {
            A[i] = sc.nextInt();
        }

        int max = A[0];

        for (int i = 1; i < 5; i++) {
            if (A[i] > max) {
                max = A[i];
            }
        }

        System.out.println("Maximum number = " + max);

        sc.close();
    }
}



/*
DECLARE A[5] : INTEGER
DECLARE I, MIN : INTEGER
FOR I = 0 TO 4
    READ A[I]
END FOR
MIN = A[0]
FOR I = 1 TO 4
    IF A[I] < MIN THEN
        MIN = A[I]
    END IF
END FOR

PRINT MIN
 */


//import java.util.Scanner;

/*public class MinArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] A = new int[5];

        for (int i = 0; i < 5; i++) {
            A[i] = sc.nextInt();
        }

        int min = A[0];

        for (int i = 1; i < 5; i++) {
            if (A[i] < min) {
                min = A[i];
            }
        }

        System.out.println("Minimum number = " + min);

        sc.close();
    }
}*/