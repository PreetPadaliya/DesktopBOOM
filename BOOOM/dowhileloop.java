import java.util.Scanner;

public class dowhileloop {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        do {
            System.out.println("Your entered number is not  between 1 to 10");
            n = input.nextInt();
        }while (n<1 || n>10);

        System.out.println(n+" is between 1 to 10");

    }
}
