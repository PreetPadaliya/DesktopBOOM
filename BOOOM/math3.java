import java.util.Scanner;

public class math3 {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        Scanner n1 = new Scanner(System.in);
        int num = n1.nextInt();

        switch (num%2 ){
            case 0:
                 System.out.println("even");
            break;

            default:
                System.out.println("odd");
        }
    }
}
