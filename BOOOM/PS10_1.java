class circle{
  public void area(){
  }
}
class cylinder extends circle{
    public void volume(){
    }
}
public class PS10_1 {
    public static void main(String[] args) {
        cylinder c = new cylinder();
        c.area();
        c.volume();
    }
}
