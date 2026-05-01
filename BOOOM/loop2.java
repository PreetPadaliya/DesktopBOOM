import java.util.Scanner;

public class loop2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        int sum=0;
        while (true) {
            System.out.println("Enter a number");

            n = input.nextInt();
            sum=sum+n;

            if (sum<100)
                continue;

           else if (sum>100) {
                System.out.println("Enetred number is greater than 100");
                break;
            }
           else if (sum==100){
                System.out.println("Done !");
                break;
            }
        }

    }
}
