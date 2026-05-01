import java.util.Scanner;

public class practice1 {
    public static void main(String[] args) {
        System.out.print("Enter the number of row : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i, j;

        for (i = 1; i <= n; i++) {
            for (j= 1 ; j<=i ; j++){
                System.out.print(j);
            }
            System.out.println();

        }
        }
    }
