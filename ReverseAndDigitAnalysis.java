import java.util.Scanner;

class ReverseAndDigitAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int reverse = 0;
        int sum = 0;
        int count = 0;

        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            sum += digit;
            count++;
            n = n / 10;
        }

        System.out.println("Reverse = " + reverse);
        System.out.println("Sum of digits = " + sum);
        System.out.println("Total digits = " + count);
    }
}