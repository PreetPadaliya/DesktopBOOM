class OK extends Thread {
    public void run() {
        while (true) {
            System.out.println("Good Morning");
        }
    }
}
class OK2 extends Thread{
    public void display(){
       while (true){
           System.out.println("Welcome");
       }
    }
}
public class PS13_1 {
    public static void main(String[] args) {
    OK o = new OK();
    OK2 k = new OK2();
    o.start();
    k.start();
    }
}
