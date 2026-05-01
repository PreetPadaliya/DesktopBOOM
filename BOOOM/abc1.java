import java.util.Scanner;

public class abc1 {
    public static void main(String[] args) {
        System.out.print("Enter the number of row: ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int alphabets = (int)'A';
        int i,j;

        for(i=0; i<n ; i++){
            alphabets=(int)'A';
            for(j=0 ; j<=i ; j++){
                System.out.print((char)(alphabets));
                alphabets++;
            }
            System.out.println();

        }
    }
}
