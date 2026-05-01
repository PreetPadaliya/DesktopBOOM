class New extends Thread{
    public void run(){
        System.out.println("Running");
    }
}
class New1 extends Thread{
    public void display(){
        System.out.println("Hello");
    }
}

public class PS13_3 {
    public static void main(String[] args) {
        New n = new New();
        New1 e = new New1();
        n.setPriority(6);
        e.setPriority(9);
        System.out.println(n.getPriority());
        System.out.println(e.getPriority());

    }
}
