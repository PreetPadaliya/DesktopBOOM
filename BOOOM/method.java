public class method {

    int sum(int x , int y){
            int z;
            z=x+y;
            return z;
        }
    public static void main(String[] args) {
        method obj1 = new method();
        int a = 18;
        int b = 7;
        int c;
        c = obj1.sum(a,b);
        System.out.println(c);
    }
}
