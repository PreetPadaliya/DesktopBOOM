class Cylinder1{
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
    public double surfaceArea(){
        return 2*3.14*radius*radius+2*3.14*radius*height ;
    }
    public double volume(){
        return 3.14*radius*radius + 2*3.14*radius*height;
    }
}

public class PS9_2 {
    public static void main(String[] args) {
        Cylinder1 c = new Cylinder1();
        c.setRadius(30);
        System.out.println("The Radius is :"+c.getRadius());
        c.setHeight(50);
        System.out.println("The Height is :"+c.getHeight());
        System.out.println(c.surfaceArea());
        System.out.println(c.volume());

    }
}

