import java.awt.*;

public class Pass_args_ref {
    public static void main(String[] args) {
        Point p1 =new Point();
        p1.x = 1;
        p1.y = 2;
        System.out.println("x="+p1.x + " y="+p1.y);

        change(p1);
        System.out.println("x="+p1.x + " y="+p1.y);
    }
    private static void change(Point a){
        a.x=2;
        a.y=1;
    }
}
