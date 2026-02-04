import java.util.Scanner;

public class DivideWithoutOperator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter dividend: ");
        int dividend = sc.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();

        int quotient = 0;

        while (dividend >= divisor) {
            dividend = dividend - divisor;
            quotient++;
        }

        System.out.println("Quotient = " + quotient);
    }
}