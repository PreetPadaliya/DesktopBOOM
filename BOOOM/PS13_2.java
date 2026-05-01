class OKK extends Thread {
    public void run() {
        while (true) {
            System.out.println("Good Morning");
        }
    }
}
class OKK2 extends Thread{
    public void display(){
        while (true){
            try {
                Thread.sleep(200);
            }
            catch (Exception e){
                System.out.println(e);
            }
            System.out.println("Welcome");
        }
    }
}
public class PS13_2 {
    public static void main(String[] args) {
        OKK o = new OKK();
        OKK2 k = new OKK2();
        o.start();
        k.start();
    }
}
