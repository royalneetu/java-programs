/*
DECLARE NUM : INTEGER
READ NUM
IF NUM > 0 THEN
    PRINT "NUMBER IS POSITIVE"

ELSE IF NUM < 0 THEN
    PRINT "NUMBER IS NEGATIVE"

ELSE
    PRINT "NUMBER IS ZERO"

END IF
 */

import java.util.Scanner;

public class IfElseIfExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            System.out.println("Number is Positive");
        } 
        else if (number < 0) {
            System.out.println("Number is Negative");
        } 
        else {
            System.out.println("Number is Zero");
        }

    }
}