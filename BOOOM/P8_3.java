class Square {
    int side;

    public int area() {
        return side * side;
    }

    public int perimeters() {
        return 4 * side;
    }


    public class PS8_3 {
        public static void main(String[] args) {
            Square sq = new Square();
            sq.side = 4;
        }
    }
}

