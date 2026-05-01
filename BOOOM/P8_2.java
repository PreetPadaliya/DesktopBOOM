class cellphone{
   public void ring(){
        System.out.println("Ringing....");
    }
    public void vibrate(){
        System.out.println("Vibrating.....");
    }
}

public class P8_2 {
    public static void main(String[] args) {
        cellphone ok = new cellphone();
        ok.ring();
        ok.vibrate();
    }
}
