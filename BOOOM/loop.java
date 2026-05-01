
import java.util.Scanner;

public class loop {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        while (n<1 &&  n>10) {
            System.out.print("your number is not between 1 to 10. Try again :");
            n = input.nextInt();
        }
            System.out.println("Your entered number is between 1 to 10 , nice !");
        }
    }




