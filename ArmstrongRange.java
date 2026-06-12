import java.util.Scanner;

public class ArmstrongRange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start range: ");
        int start = sc.nextInt();

        System.out.print("Enter end range: ");
        int end = sc.nextInt();

        System.out.println("Armstrong numbers are:");

        for (int i = start; i <= end; i++) {

            int num = i;
            int temp = num;
            int digits = 0;
            int sum = 0;

            // Count digits
            while (temp > 0) {
                digits++;
                temp /= 10;
            }

            temp = num;

            // Calculate sum of digits raised to power of digits
            while (temp > 0) {
                int rem = temp % 10;
                sum += (int) Math.pow(rem, digits);
                temp /= 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}