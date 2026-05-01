import java.util.Scanner;

public class math {
    public static void main(String[] args) {
        System.out.println("Enter your number : ");
        Scanner n1 = new Scanner(System.in);
        int num=n1.nextInt();
        if(num % 2==0){
            System.out.println("It is even number");
        }
        else{
            System.out.println("It is odd number");
        }

    }
}
