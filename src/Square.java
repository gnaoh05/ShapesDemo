public class Square extends Rectangle {

    public Square(Point centerPoint, double side) {
        super(centerPoint, side, side);
    }

    @Override
    public String getDetails() {
        return "Square [center=" + centerPoint + ", side=" + super.getDetails().split("height=")[1] + "]";
    }
}
