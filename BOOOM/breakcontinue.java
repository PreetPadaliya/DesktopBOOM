import java.util.Scanner;

public class breakcontinue {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner input = new Scanner(System.in);
        int n;
        while(true){
            System.out.println("Enter a number between 1 to 10");
            n = input.nextInt();
            if(n<1 || n>10)
                continue;
            System.out.println(n+" is between 1 to 10");
            break;

        }

    }
}
