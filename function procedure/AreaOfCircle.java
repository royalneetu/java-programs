/*
FUNCTION AOC (RAD : REAL) : REAL
    RETURN 3.14 * RAD * RAD
END FUNCTION
PRINT AOC(5)   
*/

public class AreaOfCircle {

    static double AOC(double RAD) {
        return 3.14 * RAD * RAD;
    }

    public static void main(String[] args) {

        System.out.println(AOC(5));

    }
}