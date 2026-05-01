class Cylinder{
    private int radius;
    private int height;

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

public class PS9_1 {
    public static void main(String[] args) {
        Cylinder c = new Cylinder();
        c.setRadius(30);
        System.out.println("The Radius is :"+c.getRadius());
        c.setHeight(50);
        System.out.println("The Height is :"+c.getHeight());

    }
}
