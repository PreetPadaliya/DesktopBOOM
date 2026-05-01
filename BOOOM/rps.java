import java.util.Random;
import java.util.Scanner;

public class rps {
    public static void main(String[] args) {
        System.out.print("Enter your choice between 1 (Rock) , 2 (Paper) , 3 (Scissor) : ");

        Scanner input = new Scanner(System.in);
        int user_input = input.nextInt();

        if (user_input == 1){
            System.out.println("You choose Rock");
        }
        else if (user_input == 2) {
            System.out.println("You choose Paper");
        }
        else if (user_input == 3) {
            System.out.println("You choose Scissor");
        }
        else {
            System.out.println("Please enter the valid number.");
        }

        Random var = new Random();
        int computerInput = var.nextInt(1, 3);

        if (user_input<=3){
                if (computerInput==1){
                    System.out.println("Computer choose Rock ");
                }
                else if (computerInput==2){
                    System.out.println("Computer choose Paper");
                }
                else if (computerInput==3) {
                    System.out.println("Computer choose Sissor");
            }
                else {
                    System.out.println("The number is invalid");
                }

          if (computerInput==user_input){
              System.out.println("Match Tie !");
          }
          else if (computerInput==1 && user_input==2) {
              System.out.println("You Won");
          } else if (computerInput == 2 && user_input==3) {
              System.out.println("You Won");
          } else if (computerInput == 3 && user_input == 1) {
              System.out.println("You Won");
          }
          else {
              System.out.println("Computer Won");
          }

        }

    }
}
