import java.util.Scanner;

public class PS2_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = 100;
        System.out.print("Please enter the number : ");
        int a = input.nextInt();

        if(a>n){
            System.out.println("Your entered number is greater than given number");
        }
        else if (a<n) {
            System.out.println("Your entered number is less than given number");

        }
    }
    }

