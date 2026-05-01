abstract class Pen{
    abstract void write();
    abstract void refill();
}

class fountainPen extends Pen{
    @Override
    void write() {
        System.out.println("Writing...");
    }
    @Override
    void refill() {
        System.out.println("Refilling");
    }
    void changeNib(){
        System.out.println("Changing the nib");
    }
}

public class PS11_1 {
    public static void main(String[] args) {
    fountainPen f = new fountainPen();
    f.changeNib();
    }
}
