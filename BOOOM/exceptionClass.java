import java.util.Scanner;

class Error extends Exception{
    @Override
    public String toString() {
        return "I am to String";
    }
    @Override
    public String getMessage() {
        return "I am getMessage";
    }
}

public class exceptionClass {
    public static void main(String[] args) {
        int a = 8;
        Scanner input = new Scanner(System.in);
        a = input.nextInt();
        if (a < 9){
            try {
                throw new Error();
            }
           catch (Exception e){
               System.out.println(e.getMessage());
               System.out.println(e.toString());
               e.printStackTrace();
               System.out.println("Finished");
           }
            System.out.println("Yes Finished");
        }
    }
}
