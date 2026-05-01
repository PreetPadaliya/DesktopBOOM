interface tvremote{
    void on();
    void off();
}

interface smarttvremote{
    void youtube();
    void news();
    void games();
}

class modernremote implements tvremote,smarttvremote{
    @Override
    public void on() {
        System.out.println("On!");
    }

    @Override
    public void off() {
        System.out.println("Off!");
    }

    @Override
    public void games() {
        System.out.println("Play games");
    }

    @Override
    public void youtube() {
        System.out.println("Open youtube!");
    }

    @Override
    public void news() {
        System.out.println("Watch news!");
    }
}

public class PS11_6 {
    public static void main(String[] args) {
        smarttvremote obj=new modernremote();
        obj.youtube();
        obj.games();
    }
}
