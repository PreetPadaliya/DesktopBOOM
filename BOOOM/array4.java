import java.util.Arrays;
public class array4 {
        public static void main(String[] args) {
            int[] numbers = {1, 2, 3, 4, 6, 7};
            Arrays.sort(numbers);
            System.out.println(Arrays.binarySearch(numbers,5));
            System.out.println(Arrays.binarySearch(numbers,6));
            System.out.println(Arrays.binarySearch(numbers,-3));

        }

}