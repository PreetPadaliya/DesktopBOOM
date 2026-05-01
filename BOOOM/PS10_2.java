
class rectangle {
    public double length;
    public double width;

    public rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    public double area() {
        return length * width;
    }
    public double perimeter() {
        return 2 * (length + width);
    }

    public void display() {
        System.out.println("Rectangle [Length: " + length + ", Width: " + width + "]");
    }
}
class Cuboid extends rectangle {
    private double height;

    public Cuboid(double length, double width, double height) {
        super(length, width);
        this.height = height;
    }
    public double volume() {
        return area() * height;
    }
    public double surfaceArea() {
        return 2 * (length * width + length * height + width * height);
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Cuboid [Height: " + height + "]");
    }
}
public class PS10_2 {
    public static void main(String[] args) {
        rectangle r = new rectangle(5.0, 3.0);
        System.out.println("Rectangle Info:");
        r.display();
        System.out.println("Area: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());

        Cuboid cuboid = new Cuboid(5.0, 3.0, 10.0);
        System.out.println("\nCuboid Info:");
        cuboid.display();
        System.out.println("Volume: " + cuboid.volume());
        System.out.println("Surface Area: " + cuboid.surfaceArea());
    }
}


