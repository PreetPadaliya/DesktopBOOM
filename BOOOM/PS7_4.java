public class PS7_4 {
    static void star(int n){
        for (int i = n ; i>= 1 ; i--){
            for (int j = i ; j>=1 ; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        star(4);
    }
}
