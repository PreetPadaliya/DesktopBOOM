
class Cylinder2{
    private int radius;
    private int height;

    public Cylinder2(int height, int radius) {
        this.height = height;
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }
    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    public void setRadius(int radius) {
        this.radius = radius;

    }
}

public class PS9_3 {
    public static void main(String[] args) {
        Cylinder2 c = new Cylinder2(4,5);
        c.setRadius(4);
        System.out.println("The Radius is :"+c.getRadius());
        c.setHeight(5);
        System.out.println("The Height is :"+c.getHeight());

    }
}


