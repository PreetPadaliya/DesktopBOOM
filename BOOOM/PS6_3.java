public class PS6_3 {
    public static void main(String[] args) {
        float [] marks = {77.8f , 97.7f , 99,02f , 66.5f ,78.9f};
        float sum =0;
        for (float element:marks){
            sum=sum+element;
    }
        System.out.println("The vlaue of average marks is "+sum/marks.length);
}
    }
