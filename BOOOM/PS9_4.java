class Rectangle{
    int length;
    int breadth;

    public Rectangle() {
        this.length = 4;
        this.breadth = 5;
    }
    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
        public int getLength() {
            return length;
        }

        public int getBreadth() {
            return breadth;
    }
}

public class PS9_4 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        System.out.println(r.getBreadth());
        System.out.println(r.getLength());
    }
}
