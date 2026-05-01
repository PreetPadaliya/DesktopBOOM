import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        System.out.print("Enter 1st number operator 2nd number : ");

        Scanner input = new Scanner(System.in);
        double num1 = input.nextDouble();
        char a1 = input.next().charAt(0);
        double num2 = input.nextDouble();

        if (a1=='+') {
            System.out.print(num1 + num2);
        }
            else if (a1=='-') {
            System.out.print(num1 - num2);
        }
            else if (a1=='*'){
                System.out.print(num1*num2);
        }   else if (a1=='/') {
            System.out.print(num1/num2);

        }
            else {
            System.out.print("undefine");
    }
    }
}
