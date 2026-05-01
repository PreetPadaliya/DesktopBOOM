import java.util.Scanner;

public class newpattern1 {
    public static void main(String[] args) {
        System.out.print("Enter the number of row : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int i,j;

        for (i=1; i<=n ; i++){
            for (j=1; j<=n ; j++){
                if (i==1 || i==n || j==1 || j==n)
                System.out.print(" * ");
                else
                    System.out.print("   ");
            }
            System.out.println();
        }
    }

}
