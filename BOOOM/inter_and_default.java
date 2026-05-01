interface MyCamera{
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("Good Morning");
    }
  default void record4kvideo(){
        greet();
      System.out.println("Recording in 4k");
    }
}
interface MyWifi{
    String [] getNetwork();
    void connnectToNetwork(String network);
}

class MyCellPhone{

    void callNumber(int phoneNumber){
        System.out.println("Calling..."+phoneNumber);
    }
    void pickCall(){
        System.out.println("Connecting...");
    }
    void takeSnap(){
        System.out.println("Taking Snap");
    }
}
class MySmartPhone extends MyCellPhone implements MyWifi , MyCamera{
   public void takeSnap(){
        System.out.println("Taking Snap");
    }
    public void recordVideo(){
        System.out.println("Taking Snap");
    }
   /* public void record4kvideo(){
        System.out.println("Record 4k HD quality");
    }*/
    @Override
    public String[] getNetwork() {
        System.out.println("Getting");
        String [] list = {"One","Two","Three"};
        return list;
    }
    public void connnectToNetwork(String network){
        System.out.println("Connecting to"+network);
    }
}
public class inter_and_default {
    public static void main(String[] args) {
        MySmartPhone ms = new MySmartPhone();
      //  ms.greet(); --Error because of private methode
        ms.record4kvideo();
       String[] ar = ms.getNetwork();
       for (String item : ar){
           System.out.println(item);

       }
    }
}
