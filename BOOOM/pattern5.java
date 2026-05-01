import java.util.Scanner;

public class pattern5 {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i;
        int j;
        int k;

        for (i=n ; i<=1 ; i--){
            for (j = 1 ; j <= n-i ; j++);
            System.out.println(" ");
        }
        for (k = 0 ; k<i ; k++){
            System.out.print(" *");
        }
        System.out.println();
    }
}
