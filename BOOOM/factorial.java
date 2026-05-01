   import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        System.out.println("Enter the number : ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
       int sum = 1 ;

        if (num==1 || num==0){
            System.out.println("1");
        }
        else {
            for (int i=0 ; i< num; i++) {
                sum = sum * (num - i);
            }
            System.out.println(sum);
        }

    }
}
