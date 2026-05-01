public class array3 {
    public static void main(String[] args) {
        int[] numbers = getNumbers();
        printArray();
    }

    public static  int[] getNumbers(){
       return new int [] {1,2,3,4};

    }

    public static void printArray(){
        int[] numbers = {1,2,3,4,};
        for(int i = 0; i<numbers.length ; i++){
            System.out.println(numbers[i]);       }

    }
}
