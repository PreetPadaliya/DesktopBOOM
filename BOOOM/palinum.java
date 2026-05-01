import java.util.Scanner;

public class palinum {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        int rem = 0;
        int sum = 0;
        int t = number;

        while (t>0){
            rem = t%10;
            sum = (sum*10)+rem;
            t=t/10;

        }
        System.out.println("reversed number is : " + sum);
        System.out.println(number);

        if (number == sum){
            System.out.println("Palindrome Number !");
        }
        else {
            System.out.println("Not Palindrome Number !");
        }

    }
}
