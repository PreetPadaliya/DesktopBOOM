import javax.swing.*;
import java.util.Scanner;

public class loop4 {
    public static void main(String[] args) {
        System.out.println("enter a number");

        Scanner input = new Scanner(System.in);
        int n;

        n = input.nextInt();
        int sum=1;
        for (int i=2; i <=n/2; i++)
            if(n%i==0)
            sum+=i;

            System.out.println(sum == 1 ? "prime" : "not prime");


    }
}
