import java.util.Scanner;

public class loop3 {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int sum=0;
        int i;

        for (i=1 ; i <= n/2 ; i++)

            if (n%i==0)
                sum=sum+i;
                System.out.println(sum);

    }
}
