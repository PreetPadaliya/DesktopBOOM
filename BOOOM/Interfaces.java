interface Bicycle{
    int x = 7;
    void applyBrake(int decrement);
    void speedUp(int increment);
}
interface HornBicycle{
    void kgf2();
    void yjhd();
}

class AvonCycle implements Bicycle , HornBicycle{
    @Override
    public void applyBrake(int decrement) {
        System.out.println("Applying brake");
    }

    @Override
    public void speedUp(int increment) {
        System.out.println("Applying SpeedUp");
    }

    @Override
    public void kgf2() {
        System.out.println("KGF Chapter-2");
    }

    @Override
    public void yjhd() {
        System.out.println("Yeh Jawaani Hai Deewaani");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        AvonCycle a = new AvonCycle();
        a.applyBrake(2);
        a.speedUp(3);
        System.out.println(a.x); // ---You can create properties in Interfaces
       // a.x=18; --- You can not modify the value of Interfaces
        a.kgf2();
        a.yjhd();

    }
}
