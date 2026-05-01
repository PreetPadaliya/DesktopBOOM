import java.util.*;
public class abc {
    public static void main(String[] args) {
        System.out.println("Enter number of row: ");
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int alphabets = (int) 'A';

        for(int i=0; i<rows; i++){
            for(int j=0; j<=i; j++){
                System.out.print((char)alphabets);
            }
            alphabets++;
            System.out.println();
        }
    }
}