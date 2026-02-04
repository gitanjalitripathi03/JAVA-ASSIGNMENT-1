import java.util.Scanner;

public class MultiplyWithoutStar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = 0;

        while (b != 0) {
            if ((b & 1) == 1) {
                result = result + a;
            }
            a = a << 1;
            b = b >> 1;
        }

        System.out.println("Result = " + result);
    }
}