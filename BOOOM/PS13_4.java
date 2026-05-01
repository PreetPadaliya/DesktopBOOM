class Neww extends Thread{
    public void run(){
        System.out.println("Running");
    }
}
class Neww1 extends Thread{
    public void display(){
        System.out.println("Hello");
    }
}

public class PS13_4 {
    public static void main(String[] args) {
        Neww n = new Neww();
        Neww1 e = new Neww1();
        n.setPriority(6);
        e.setPriority(9);
        System.out.println(n.getPriority());
        System.out.println(e.getPriority());
        System.out.println(e.getState()); // Before starting e Thread It gives NEW state
        e.start();
        System.out.println(e.getState()); // After starting e Thread It gives RUNNABLE state

    }
}
