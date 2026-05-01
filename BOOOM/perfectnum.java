import java.util.Scanner;

public class perfectnum {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int sum = 0;

        for (int i = 1 ; i < num ; i++){
           if (num%i==0){
               sum += i;
           }
        }
        if (sum==num){
            System.out.println("Perfectt Number !");
        }
        else {
            System.out.println("Not Perfectt Number !");
        }
    }
}
