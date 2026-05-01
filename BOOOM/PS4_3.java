import java.util.Scanner;

public class PS4_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the income in Lakhs per annum : ");
        float tax = 0;
        float income = input.nextFloat();
        if (tax<=2.5f){
            tax = tax+0;
        }

        if(income>2.5f && income<5f){
            tax = tax + 0.05f *(income - 2.5f);
        }
        else if (income>=5f && income<10f) {
            tax = tax + 0.05f * (5f - 2.5f );
            tax = tax + 0.2f * (income - 2.5f);
        }
        else if (income>=10f){
            tax = tax + 0.05f * (5f - 2.5f);
            tax = tax + 0.2f * (10f - 2.5f);
            tax = tax + 0.3f * (income - 10f);

        }
        System.out.println("total tax paid by the empolyee :" + tax);

    }
}
