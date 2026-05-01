import java.util.Scanner;

public class armnum {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        int rem = 0;
        int sum = 0;
        int t = num;

        while (t>0){
            rem  = t%10;
            sum = sum+(rem*rem*rem);
            t=t/10;
        }
        if (sum==num){
            System.out.print("It is armstrong number !");
        }
        else {
            System.out.print("It's not armstrong number");
        }
    }
}
