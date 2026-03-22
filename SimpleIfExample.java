/*
DECLARE NUM : INTEGER
READ NUM
IF NUMB > 0 THEN
    PRINT "NUMBER IS POSITIVE"
END IF
 */

import java.util.Scanner;

public class SimpleIfExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            System.out.println("Number is Positive");
        }

    }
}