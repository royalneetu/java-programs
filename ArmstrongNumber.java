/*
DECLARE N : INTEGER
DECLARE TEMP : INTEGER
DECLARE REM : INTEGER
DECLARE SUM : INTEGER

SET SUM = 0
READ N
TEMP = N
WHILE N > 0
    REM = N % 10
    SUM = SUM + (REM * REM * REM)
    N = N / 10
END WHILE

IF TEMP = SUM THEN
    PRINT "ARMSTRONG NUMBER"
ELSE
    PRINT "NOT ARMSTRONG NUMBER"
END IF
 */
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N, TEMP, REM, SUM = 0;

        System.out.print("Enter a number: ");
        N = sc.nextInt();

        TEMP = N;

        while (N > 0) {
            REM = N % 10;
            SUM = SUM + (REM * REM * REM);
            N = N / 10;
        }

        if (TEMP == SUM) {
            System.out.println("ARMSTRONG NUMBER");
        } else {
            System.out.println("NOT ARMSTRONG NUMBER");
        }

    }
}