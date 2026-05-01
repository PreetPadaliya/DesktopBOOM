import java.util.Scanner;

public class PS4_6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the websiteL : ");
        String site = input.next();

        if (site.endsWith(".com")){
            System.out.println("It is a Commercial website");
        }
        else if (site.endsWith(".org")) {
            System.out.println("It is an organization website");
        }
        else if (site.endsWith(".in")) {
            System.out.println("It is an Indian website");

        }
    }
}