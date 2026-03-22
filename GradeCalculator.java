/*
DECLARE CN : INTEGER
DECLARE CD : INTEGER
DECLARE PM : INTEGER
DECLARE DBMS : INTEGER
DECLARE ML : INTEGER
READ = CN,CD,PM,DBMS,ML
DECLARE PER : REAL

PER = CN+CD+PM+DBMS+ML / 5

IF PER >= 90 THEN
    PRINT "GRADE A+"

IF PER >= 80 THEN
    PRINT "GRADE A"

IF PER >= 70 THEN
    PRINT "GRADE B+"

IF PER >= 60 THEN
    PRINT "GRADE B"

IF PER >= 50 THEN
    PRINT "GRADE C"

IF PER >= 40 THEN
    PRINT "GRADE D"

ELSE 
    PRINT "GRADE F"

END IF

*/

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int CN, CD, PM, DBMS, ML;
        double PER;

        System.out.println("Enter marks of CN, CD, PM, DBMS, ML:");
        CN = sc.nextInt();
        CD = sc.nextInt();
        PM = sc.nextInt();
        DBMS = sc.nextInt();
        ML = sc.nextInt();

        PER = (CN + CD + PM + DBMS + ML) / 5.0;

        System.out.println("Percentage = " + PER);

        if (PER >= 90) {
            System.out.println("GRADE A+");
        }

        else if (PER >= 80 && PER < 90) {
            System.out.println("GRADE A");
        }

        else if (PER >= 70 && PER < 80) {
            System.out.println("GRADE B+");
        }

        else if (PER >= 60 && PER < 70) {
            System.out.println("GRADE B");
        }

        else if (PER >= 50 && PER < 60) {
            System.out.println("GRADE C");
        }

        else if (PER >= 40 && PER < 50) {
            System.out.println("GRADE D");
        }

        if (PER < 40) {
            System.out.println("GRADE F");
        }

    }
}