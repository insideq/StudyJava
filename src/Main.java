public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[5];

        shapes[0] = new Rectangle("Blue", 5, 3);
        shapes[1] = new Circle("Yellow", 5.5);
        shapes[2] = new Triangle("Red", 3, 4, 5);
        shapes[3] = new Circle("Green", 6.3);
        shapes[4] = new Rectangle("Brown", 2.4, 5.2);

        for (Shape shape : shapes){
            if (shape.getArea() > 100)
                System.out.println(shape.getClass().getSimpleName() + " " + String.format("%.2f", shape.getArea()) + " Это крупная фигура!");
        }

        ShapeUtils.printShapes(shapes);
    }
}