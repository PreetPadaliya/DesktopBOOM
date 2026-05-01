import java.util.Scanner;

public class loop14 {
    public static void main(String[] args) {
        System.out.println("Enetr the number : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int i;
        int j;

        for (i=1 ; i<=n ; i++){
            for (j=1 ; j<=n ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
