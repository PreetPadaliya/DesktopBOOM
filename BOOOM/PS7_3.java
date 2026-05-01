public class PS7_3 {
    static int rec(int x){
        if (x==1){
            return 1;
        }
            return x + rec(x-1);
        }
    public static void main(String[] args) {
    int ans = rec(5);
        System.out.println(ans);
    }
}
