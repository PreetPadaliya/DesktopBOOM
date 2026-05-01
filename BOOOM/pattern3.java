import java.util.Scanner;

public class pattern3 {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i;
        int j;

        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
            for (i = n; i >= 1; i--) {
            for (j = 1; j <= i-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}