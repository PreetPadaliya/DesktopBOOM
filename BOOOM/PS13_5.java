class Newww extends Thread{
    public void run(){
        System.out.println("Running");
    }
}
class Newww1 extends Thread{
    public void display(){
        System.out.println("Hello");
    }
}

public class PS13_5 {
    public static void main(String[] args) {
        Newww n = new Newww();
        Newww1 e = new Newww1();
        n.setPriority(6);
        e.setPriority(9);
        System.out.println(n.getPriority());
        System.out.println(e.getPriority());
        System.out.println(e.getState()); // Before starting e Thread It gives NEW state
        System.out.println(Thread.currentThread().getState()); // It gives RUNNABLE state
        e.start();
        System.out.println(e.getState()); // After starting e Thread It gives RUNNABLE state
        System.out.println(Thread.currentThread().getState()); // It gives RUNNABLE state
    }
}
