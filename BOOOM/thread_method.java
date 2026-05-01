class MyThr1 extends Thread{
    public void run(){
        while (true) {
            System.out.println("Thank you");
        }
    }
}
class MyThr2 extends Thread{
    public void run(){
        while (true) {
            System.out.println("Thank you");
        }
    }
}

public class thread_method {
    public static void main(String[] args) {
        MyThr1 t1 = new MyThr1();
        MyThr1 t2 = new MyThr1();
    
        t1.start();
        t2.start();
    }
}
