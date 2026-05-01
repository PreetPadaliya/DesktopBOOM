import java.util.Scanner;

public class nestedTry_Catch {
    public static void main(String[] args) {
        int [] marks = new int[3];
        marks[0] = 18;
        marks[1] = 7;
        marks[2] = 17;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of Index : ");
        int num = input.nextInt();

        try {
            System.out.println("Welcome !!!");
            try {
                System.out.println(marks[num]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Sorry this index dosent exist");
                System.out.println("Exception in level 2");
            }
        }
        catch (Exception e){
            System.out.println("Exception in level 1");
        }
    }

}
