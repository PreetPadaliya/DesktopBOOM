import java.util.Scanner;

public class star2 {
    public static void main(String[] args) {
        System.out.print("Enter number of row :");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i,j,k;

        for (i=1 ; i<=n ; i++){
            for (j=n ; j>i ; j-- ){
                System.out.print(" ");
            }
            for (k=1 ; k<=i ; k++ ){
                System.out.print(i+" ");
            }
            System.out.println();
        }

    }
}
