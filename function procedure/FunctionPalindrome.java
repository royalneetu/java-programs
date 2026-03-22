/*
START

FUNCTION PAL(N : INTEGER) : INTEGER
    DECLARE TEMP, REM, REV : INTEGER
    SET REV = 0
    TEMP = N

    WHILE N > 0
        REM = N % 10
        REV = REV * 10 + REM
        N = N / 10
    END WHILE

    IF TEMP = REV THEN
        RETURN 1
    ELSE
        RETURN 0
    END IF
END FUNCTION

PRINT PAL(121)

STOP */

public class FunctionPalindrome {

    static int PAL(int N) {

        int TEMP = N;
        int REM, REV = 0;

        while (N > 0) {
            REM = N % 10;
            REV = REV * 10 + REM;
            N = N / 10;
        }

        if (TEMP == REV)
            return 1;
        else
            return 0;
    }

    public static void main(String[] args) {

        System.out.println(PAL(121));

    }
}