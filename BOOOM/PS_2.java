import java.util.Scanner;

public class PS_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the marks of Maths : ");
        int a = input.nextInt();
        System.out.print("Enter the marks of Chemistry : ");
        int b = input.nextInt();
        System.out.print("Enter the marks of Physics : ");
        int c = input.nextInt();

        double result0 = a+b+c;
        double result1 = result0/300;
        double result2 = result1*100;
        System.out.println(result2);

    }
}
