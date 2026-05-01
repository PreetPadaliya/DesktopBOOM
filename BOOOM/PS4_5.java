import java.util.Scanner;

public class PS4_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of year : ");
        int a = input.nextInt();

        if (a%4==0){
            System.out.println("Entered year is leap year");
        }
        else {
            System.out.print("Entered year is not leap year");
        }

    }
}
