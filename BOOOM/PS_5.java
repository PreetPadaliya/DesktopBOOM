import java.util.Scanner;

public class PS_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number : ");


        if (input.hasNextInt()){
            System.out.print("Your entered number is a Integer");
        }
        else {
            System.out.print("Your entered number is not a Integer");
        }
    }
}
