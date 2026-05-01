public class PS7_8 {
    static void starRec(int  n){
        if (n>0){
            starRec(n-1);
            for (int i=1 ; i<=n ; i++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        starRec(4);
    }
}
