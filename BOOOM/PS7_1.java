public class PS7_1 {
    static void table(int x) {
        // int mul;
        for (int i = 1; i <= 10; i++) {
            //   mul = x*i;
            System.out.format("%d X %d = %d \n", x, i, x * i);
        }
    }
    public static void main(String[] args) {
        table(3);
    }
}
