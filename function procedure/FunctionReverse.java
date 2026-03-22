/*
START

FUNCTION REVNUM(N : INTEGER) : INTEGER
    DECLARE REM, REV : INTEGER
    SET REV = 0

    WHILE N > 0
        REM = N % 10
        REV = REV * 10 + REM
        N = N / 10
    END WHILE

    RETURN REV
END FUNCTION

PRINT REVNUM(1234)

STOP */

public class FunctionReverse {

    static int REVNUM(int N) {

        int REM, REV = 0;

        while (N > 0) {
            REM = N % 10;
            REV = REV * 10 + REM;
            N = N / 10;
        }

        return REV;
    }

    public static void main(String[] args) {

        System.out.println(REVNUM(1234));

    }
}