import java.util.Scanner;

public class PS4_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Subject 1 marks : ");
        int s1 = input.nextInt();
        System.out.print("Enter Subject 2 marks : ");
        int s2 = input.nextInt();
        System.out.print("Enter Subject 3 marks : ");
        int s3 = input.nextInt();

        float total = s1+s2+s3;
        float per = total*100/300;
        System.out.println(per);

        if (per>33){
            System.out.println("Horray , Pass !");
        }
        else{
            System.out.println("Sorry , Better luck for next time ");

        }

    }
}
