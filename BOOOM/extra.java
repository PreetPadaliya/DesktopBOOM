import java.util.Scanner;
public class extra {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n1,n2,n3,n4,n5;
        int sum = 0;

        while (true) {
            System.out.println("Enter five numbers : ");
            n1 = input.nextInt();
            n2= input.nextInt();
            n3 = input.nextInt();
            n4= input.nextInt();
            n5 = input.nextInt();

            sum = sum + n1;
            sum = sum + n2;
            sum = sum + n3;
            sum = sum + n4;
            sum = sum + n5;

            System.out.println("Total = "+sum);
            break;
        }
    }

}