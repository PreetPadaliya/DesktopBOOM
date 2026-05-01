class Phone{
    public void ShowTime(){
        System.out.println("Good Morning , Its 8 am");
    }
    public void on(){
        System.out.println("Turning on Phone");
    }
    public void music1(){
        System.out.println("Turning on Phone");
    }
}
class SmartPhone extends Phone{
    public void music(){
        System.out.println("Music...");
    }
    public void on(){
        System.out.println("Turning on SmartPhone");
    }
}
public class dynamic_method_dispatch {
    public static void main(String[] args) {
        /*Phone p = new Phone();
        SmartPhone s = new SmartPhone();
        p.name();*/
        Phone obj = new SmartPhone(); //Super class to Subclass allowed
        //SmartPhone obj1 = new Phone(); --Subclass to Superclass Not allowed
        obj.on();
        obj.ShowTime();
        obj.music1();
       // obj.music(); --Not Allowed
    }
}
