public class PS7_5 {
    //fibonacci numbers = 0,1,1,2,3,5,8,13,21,34,55
    static int fibo(int x){
        if (x==1){
         return 0;
        }
        else if (x==2) {
          return 1;
        }
        else {
          return fibo(x-1)+fibo(x-2);
        }

    }
    public static void main(String[] args) {
        int result = fibo(5);
        System.out.println(result);
    }
}
