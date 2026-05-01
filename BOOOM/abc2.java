import java.util.Scanner;

public class abc2 {
    public static void main(String[] args) {
        System.out.print("Enter the number of row ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i,j;
        int alphabets = (int)'A';

        for (i=1; i<=n ; i++){
            alphabets = (int)'A';
            for (j=n ; j>i ; j--){
                System.out.print(" ");
            }
            for (j=1 ; j<=i ; j++){
                System.out.print(" "+(char)(alphabets));
                alphabets++;
            }
            System.out.println();
        }
    }
}
