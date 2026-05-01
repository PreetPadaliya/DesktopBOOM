import java.util.Scanner;

public class arrayex_2 {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,6,7,8};
        int sum = numbers[0] + numbers[1] + numbers[2] + numbers[3] + numbers[4] + numbers[5];
        System.out.println(sum);

        int product =numbers[0] * numbers[1] * numbers[2] * numbers[3] * numbers[4] * numbers[5];
        System.out.println(product);

        int average =(numbers[0] + numbers[1] + numbers[2] + numbers[3] + numbers[4] + numbers[5])/6;
        System.out.println(average);
    }
}
