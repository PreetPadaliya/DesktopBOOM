abstract class Telephone{
   abstract void ring();
   abstract void lift();
   abstract void disconnect();
}
class SmartTelephone extends Telephone{
    public void ring(){
        System.out.println("Ringing...");
    }
    public void lift(){
        System.out.println("Lifting...");
    }
    public void disconnect(){
        System.out.println("Disconnecting...");
    }
    public void gps(){
        System.out.println("Opening GPS...");
    }
}
public class PS11_4 {
    public static void main(String[] args) {
     Telephone t = new SmartTelephone();
     t.disconnect();
     //t.gps -- it gives an error because , Telephone doesn't have gps() method.
    }
}
