/*
START

FUNCTION FACT(N : INTEGER) : INTEGER
    DECLARE I, F : INTEGER
    SET F = 1

    FOR I = 1 TO N
        F = F * I
    END FOR

    RETURN F
END FUNCTION

PRINT FACT(5)

STOP */

public class FunctionFactorial {

    static int FACT(int N) {

        int F = 1;

        for (int i = 1; i <= N; i++) {
            F = F * i;
        }

        return F;
    }

    public static void main(String[] args) {

        System.out.println(FACT(5));

    }
}