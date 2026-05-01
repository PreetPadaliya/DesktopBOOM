import java.util.Scanner;

public class PS_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st number : ");
        int a = input.nextInt();

        System.out.print("Enter 2nd number : ");
        int b = input.nextInt();

        System.out.print("Enter 3rd number : ");
         int c = input.nextInt();

        int result = a+b+c;
        System.out.println(result);



    }
}
