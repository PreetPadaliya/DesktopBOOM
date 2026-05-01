import java.util.Scanner;

public class ErrorDemo {
    public static void main(String[] args) {

        // SYNTAX ERROR DEMO
        // int a = 0 // No semicolon
        // b = 18 ; // B is not declared

        // LOGICAL ERROR DEMO
        // write a program to print prime numbers between and 1 to 10
        System.out.println(2);
        for (int i = 1 ; i<5 ; i++) {
            System.out.println(2 * i + 1);
        }
        // RUNTIME ERROR DEMO
            Scanner input = new Scanner(System.in);
            int p = input.nextInt();
            System.out.println("The devision with 1000 is :" + 1000/p);
            // here if we input 0 or any other characters so in run time compiler gives an error
    }
}
