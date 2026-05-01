import java.util.Scanner;

public class PS_4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of kilometer");
        double k = input.nextDouble();

        //convert : kilometers to miles //
        double m = k*0.621361192;

        System.out.println(m);
    }
}
