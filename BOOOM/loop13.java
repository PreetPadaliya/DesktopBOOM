import java.util.Scanner;

public class loop13 {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int i;
        int j;
        int k;
        for(i=1; i<=n; i++){
            for(j=1; j<=2*n-1; j++){
                if((i==n)||(i+j-1==n)||(n+i-1==j)){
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
