class Mythr1 extends Thread{
    public Mythr1(String name){
        super(name);
    }
    public void run(){
        System.out.println("Thank you"+ this.getName());
    }

    public class Thread_priorities {
        public static void main(String[] args) {
            Mythr1 t1 = new Mythr1("Preet1");
            Mythr1 t2 = new Mythr1("Preet2");
            Mythr1 t3 = new Mythr1("Preet3");
            Mythr1 t4 = new Mythr1("Preet4");
            Mythr1 t5 = new Mythr1("Preet5");
            t1.start();
            t2.start();
            t3.start();
            t4.start();
            t5.start();
        }

    }
}
