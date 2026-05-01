import java.util.Scanner;

public class star3 {
    public static void main(String[] args) {
        System.out.println("Enter a number of row : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int i,j;

        for (i=1 ; i<=n ; i++){
            for(j=n ; j>i ; j--){
                System.out.print(" ");
            }
            for (j=1 ; j<=i ; j++){
                if (i%2 == 0)
                    System.out.print("* ");
                else
                    System.out.print(i/2+1+" ");
            }
            System.out.println();
        }
    }
}
