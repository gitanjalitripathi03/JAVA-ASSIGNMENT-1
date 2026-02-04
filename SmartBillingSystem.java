import java.util.Scanner;

class SmartBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter item price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quant = sc.nextInt();

        double total = price * quant;
        double dscnt = 0;

        if (total >= 5000) {
            dscnt = total * 0.10;
        } else if (total >= 2000) {
            dscnt = total * 0.05;
        }

        double dscntdAmount = total - dscnt;
        double gst = dscntdAmount * 0.18;
        double finalAmount = dscntdAmount + gst;

        System.out.println("Final Payable Amount = " + finalAmount);
    }
}