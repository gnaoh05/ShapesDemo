import java.util.ArrayList;

public  class MainProgram {
    public static void main(String[] args) {
        ArrayList<Shape>  shapes = new ArrayList<>();

        shapes.add(new Rectangle(new Point(1, 1), 4, 5));
        shapes.add(new Square(new Point(2, 2), 3));
        shapes.add(new Circle(new Point(0, 0), 2.5));

        System.out.println("Số lượng hình đã khởi tạo: " + shapes.size());

        System.out.println("\nDanh sách chi tiết các hình:");
        for (Shape shape : shapes) {
            System.out.println(shape.getDetails());
        }
        
        System.out.println("\nDanh sách tâm điểm:");
        for (Shape shape : shapes) {
            System.out.println(shape.getCenterPoint());
        }

    }
}