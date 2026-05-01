import java.util.Scanner;

public class math2 {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        Scanner n1 =new Scanner(System.in);
        int num=n1.nextInt();

        if(num>10){
            System.out.println("Your number is greater than 10");

        }
        else if(num==10) {
            System.out.println("Your number is 10");

        }
        else{
            System.out.println("Your number is less than 10");
        }
    }
}
