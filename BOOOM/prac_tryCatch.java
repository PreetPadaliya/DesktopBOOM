import java.util.Scanner;

public class prac_tryCatch {
    public static void main(String[] args) {
        int[] marks = new int[3];
        marks[0] = 18;
        marks[1] = 7;
        marks[2] = 17;
        Scanner input = new Scanner(System.in);
        boolean flag = true;
        while (flag) {
            System.out.print("Enter the value of Index : ");
            int num = input.nextInt();

            try {
                System.out.println("Welcome !!!");
                try {
                    System.out.println(marks[num]);
                    break;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Sorry this index dosent exist");
                    System.out.println("Exception in level 2");
                }
            } catch (Exception e) {
                System.out.println("Exception in level 1");
            }
        }
        System.out.println("Thank you !");
    }
}
