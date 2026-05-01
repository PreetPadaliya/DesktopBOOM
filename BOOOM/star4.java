import java.util.Scanner;

public class star4 {
    public static void main(String[] args) {
        System.out.println("Enter number of row : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i,j,k=0;

        for (i=1 ; i<=n ; i++){
            for(j=n ; j>i ; j--){
                System.out.print(" ");
            }
            for (j=1 ; j<=i ; j++){
                System.out.print(" *");
            }
            System.out.println();

        }
        for (i=n-1 ; i>=1 ; i--){
            for(j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for (j=1 ; j<=i ; j++){
                System.out.print(" *");
            }
            System.out.println();
        }

    }
}
