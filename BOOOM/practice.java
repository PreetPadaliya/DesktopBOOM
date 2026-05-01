import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        System.out.print("Enter the number of roww : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i, j;
        int alpha = (int) 'A';

        for (i = 1; i <= n; i++) {
            for (j = n; j >= i; j--) {
                System.out.print(" ");
            }
            for (j = 1; j <= i; j++) {
                System.out.print(" " + (char) (alpha));

            }
            System.out.println();
            alpha++;
        }
    }
}