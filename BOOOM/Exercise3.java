import java.util.Random;
import java.util.Scanner;

class Game{
       public int number;
       public int inputNumber;
       public int noOfGusses;

/*    public int getNoOfGusses(){
        return noOfGusses;
    }
    public void setNoOfGusses(int noOfGusses){
        this.noOfGusses=noOfGusses;
    }*/
       Game(){
        Random r = new Random();
        number = r.nextInt(100);
}

    void takeUserInput(){
        System.out.println("Guess a number : ");
        Scanner input = new Scanner(System.in);
            inputNumber = input.nextInt();
    }

    boolean isCorrectNumber(){
    if(inputNumber == number){
        System.out.println("Yes you are Right");
    }
    else if (inputNumber>number) {
        System.out.println("Too Highh...");
    } else if (inputNumber<number) {
        System.out.println("Too Low");
    }
        return false;
    }

}
public class Exercise3 {
    public static void main(String[] args) {

        Game g = new Game();
        boolean a = false;
        while (!a){
            g.takeUserInput();
            a=g.isCorrectNumber();
           /* System.out.println(a);*/
        }
    }
}
