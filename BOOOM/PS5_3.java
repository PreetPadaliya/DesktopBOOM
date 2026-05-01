import java.util.Scanner;

public class PS5_3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Please enter a number : ");
        int num = input.nextInt();

        int mul = 0;

        for (int i = 1 ; i<=10 ; i++){
            System.out.println(num * i);

        }
    }
}
