import java.util.Scanner;

public class newpattern2 {
    public static void main(String[] args) {
        System.out.print("Enter the number of row :  ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int i, j;

        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (i = n - 1; i >= 1; i--) {
            for (j = i; j >= 1; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
      }
    }
