import java.util.Scanner;

public class specificExceptions {
    public static void main(String[] args) {
        int [] marks = new int[3];
        marks[0] = 18;
        marks[1] = 7;
        marks[2] = 17;
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the array index");
        int num = input.nextInt();

        System.out.println("The number devided by : ");
        int div = input.nextInt();

        try {
            System.out.println("The value of array index is " + marks[num]);
            System.out.println("The result of division is " + marks[num]/div);
        }
      /*  catch (Exception e){
            System.out.println("The reason of this error is :");        : FOR BOTH EXCEPTIONS
            System.out.println(e);
        }*/

        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException occured");  // FOR ARRAY EXCEPTION
            System.out.println(e);
        }

        catch (ArithmeticException e){
            System.out.println("ArithmeticException occured");      // FOR ARITHMETIC
            System.out.println(e);
        }
    }
}
