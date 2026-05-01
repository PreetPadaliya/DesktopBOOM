class Circle{
    int radius;
    int Perimeters;
    int area;
    public void setArea(int area) {
        this.area = area;
    }
    public int getArea() {
        return area;
    }
    public int setPerimeters(){
        return Perimeters;
    }
    public int getPerimeters() {
        return Perimeters;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }
    public int getRadius() {
        return radius;
    }
}
public class Exe {
    public static void main(String[] args) {
        Circle c1= new Circle();
        c1.Perimeters=27;
        c1.radius=4;
        c1.area=88;
        System.out.println(c1.getPerimeters());
        System.out.println(c1.getRadius());
        System.out.println(c1.getArea());
    }
}
