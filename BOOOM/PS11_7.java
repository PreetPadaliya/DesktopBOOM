interface tvremote1{
    void on();
    void off();
}

interface smarttvremote1{
    void youtube();
    void news();
    void games();
}
    
class tv implements tvremote1{
    @Override
    public void on() {
        System.out.println("On!");
    }

    @Override
    public void off() {
        System.out.println("Off!");
    }


}
        public class PS11_7 {
            public static void main(String[] args) {
                tv obj=new tv();
                obj.on();
            }
}
