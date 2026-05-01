public class PS6_2 {
    public static void main(String[] args) {
        int num = 21;
        int[] numbers = {1, 7, 16, 21};
        boolean isInArray = false;
        for (int element : numbers) {
            if (num == element) {
                isInArray = true;
                break;
            }
        }
            if (isInArray=true){
                System.out.println("The number is in the array");
            }
            else {
                System.out.println("The number is not in array");
            }
        }
    }

