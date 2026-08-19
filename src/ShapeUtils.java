public class ShapeUtils {
    public static void printShapes(Shape[] shapes){
        for (Shape shape : shapes){
            System.out.println(shape.getClass().getSimpleName() + ", Color: " + ((AbstractShape)shape).getColor() + ", Area: " + String.format("%.2f", shape.getArea()));
        }
    }
}
