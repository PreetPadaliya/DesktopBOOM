import java.util.Scanner;

public class loop14_1 {
    public static void main(String[] args) {
        System.out.println("Enter the number : ");

        Scanner input =new Scanner(System.in);
        int n = input.nextInt();
        int i;
        int j;

        for (i=1 ; i<=n ; i++){
            for(j=1; j<=n ; j++){
                System.out.print("");
                if((i==n)||(i==1)||(j==1)||(j==n)){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println("");


        }
    }
}
