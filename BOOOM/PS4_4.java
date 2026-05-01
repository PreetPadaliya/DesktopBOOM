import java.util.Scanner;

public class PS4_4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number between 1 to 7 : ");
        int num = input.nextInt();

        switch (num){
            case 1:
                System.out.print("Its Monday !");
                break;

            case 2:
                System.out.print("Its Tuesday !");
                break;

            case 3:
                System.out.print("Its Wednesday !");
                break;

            case 4:
                System.out.print("Its Thursday !");
                break;

            case 5:
                System.out.print("Its Friday !");
                break;

            case 6:
                System.out.print("Its Saturday !");
                break;

            case 7:
                System.out.print("Its Sunday !");
                break;

            default:
                System.out.print("Invalid number");
        }
    }
}
