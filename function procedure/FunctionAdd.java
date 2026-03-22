/*
FUNCTION ADD (A:INTEGER,B:INTEGER): INTEGER
    RETURN A+B
END FUNCTION
PRINT ADD(2,3)
*/
public class FunctionAdd {

    static int ADD(int A, int B) {
        return A + B;
    }

    public static void main(String[] args) {

        System.out.println(ADD(2, 3));

    }
}