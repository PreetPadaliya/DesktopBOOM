import java.util.Random;
import java.util.Scanner;

public class RPS_GAME {
    public static void main(String[] args) {

        System.out.print("Enter 1 for Rock // " + "Enter 2 for Paper // " + "Enter 3 for Scissor : ");
        Scanner input = new Scanner(System.in);
        int userInput = input.nextInt();

        Random var = new Random();
        int computerInput = var.nextInt(1, 3);
        switch (userInput) {
            case 1 -> System.out.println("You choose Rock");
            case 2 -> System.out.println("You choose Paper");
            case 3 -> System.out.println("You choose Scissor");
            default -> System.out.println("Please enter valid number");
        }


        if (userInput<=3){
            switch (computerInput) {

                case 1 -> System.out.println("Computer choose Rock");
                case 2 -> System.out.println("Computer choose Paper");
                case 3 -> System.out.println("Computer choose Scissor");

            }

        }

        if (userInput == 1 && computerInput == 2) {
            System.out.println("Computer won !");
        }
        else if (userInput == 1 && computerInput == 1) {
            System.out.println("Match Tied");
        }
        else if (userInput == 2 && computerInput == 3) {
            System.out.println("Computer won !");
        }
        else if (userInput == 2 && computerInput == 2) {
            System.out.println("Match Tied");
        }
        else if (userInput == 3 && computerInput == 3) {
            System.out.println("Match Tied");
        }
        else if (userInput == 3 && computerInput == 1) {
            System.out.println("Computer won !");
        }
        else if (userInput>3) {
            System.out.println("No result ");
        }
        else {
            System.out.println("Congratulations , You won ! ");

        }
    }
}