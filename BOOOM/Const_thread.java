class Mythr extends Thread{
    Mythr(String name){
        super(name);
    }
  /*  public void run(){
        while (true) {
            System.out.println("I am a thread");
        }
    }*/
}

public class Const_thread {
    public static void main(String[] args) {
        Mythr t1 = new Mythr("Preet");
        t1.start();
        System.out.println("The id of thread t is : " + t1.getId());
        System.out.println("The name of thread t is : " + t1.getName());

        Mythr t2 = new Mythr("Padaliya");
        t2.start();
        System.out.println("The id of thread t is : " + t2.getId());
        System.out.println("The name of thread t is : " + t2.getName());
    }
}
