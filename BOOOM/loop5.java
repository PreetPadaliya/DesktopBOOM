import java.util.Scanner;

public class loop5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n= input.nextInt();
        int max = n;
        int min = n;

        while (true) {
            n = input.nextInt();

            if(n>0)

            if (n<0)
                break;

            if (n >max)
                max=n;

            if (n<min)
                min=n;

        }
        System.out.println("max "+max +"min "+min);
    }
}