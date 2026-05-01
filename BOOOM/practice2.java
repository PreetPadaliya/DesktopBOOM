import java.util.Scanner;

public class practice2 {
    public static void main(String[] args) {
        System.out.print("Enter the number of row : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i,j,k;

        for (i=1 ; i<=n ; i++){
            for (j=n ; j>i ; j--){
                System.out.print(" ");
            }
            for (j=i ; j>=1 ; j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
