import java.util.*;

public class star {
    public static void main(String[] args) {
        System.out.println("Enter a number");

        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();

        int i,j,k;

        for(i = 0; i<rows; i++){
            for(j = rows - i; j>1; j--){
                System.out.print(" ");
            }
            for(j = 0; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
}
