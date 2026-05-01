import java.util.Scanner;

public class luckynumber {
    public static void main(String[] args) {
        System.out.println("Enter your four numbers : ");
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        int f1 = n % 10;
        int f2 = (n / 10) % 10;
        int f3 = (n / 100) % 10;
        int f4 = (n / 1000) % 10;

        if (n <= 999 || n > 9999) {
            System.out.println("not valid , please enter four numbers");
        }
        else{
            if (f1 + f2 == f3 + f4) {
                System.out.println("lucky");
            } else {
                System.out.println("not lucky");
            }
        }



    }
}

