public class PS7_9 {
    static float conver(float c){
        float Fahren = ((9f/2f) * c+32f);
        return Fahren;
    }
    public static void main(String[] args) {
      float ans = conver(18f);
        System.out.println(ans);
    }
}

