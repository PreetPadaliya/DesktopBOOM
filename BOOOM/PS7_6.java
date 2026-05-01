public class PS7_6 {
    static int avg(int ...arr){
        int result=0;
        for(int element:arr){
            result = result+element;
        }
        return (result/arr.length);
    }

    public static void main(String[] args) {
        int ans = avg(1,2,3,4,5,6,7);
        System.out.print("The avg of numbers passed as arguments are "+ans);
    }
}
