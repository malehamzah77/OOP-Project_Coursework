public class ShapeDemo {
    public static void main(String[] args) {
        System.out.println(" SHAPE DEMO STARTING ");
        
        Circle circle = new Circle(5.0);
        System.out.println(circle);
        System.out.println("Area: " + circle.getArea());
        System.out.println("Perimeter: " + circle.getPerimeter());
        
        Rectangle rect = new Rectangle(4.0, 6.0);
        System.out.println(rect);
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());
        
        Triangle tri = new Triangle(3.0, 4.0, 5.0);
        System.out.println(tri);
        System.out.println("Area: " + tri.getArea());
        System.out.println("Perimeter: " + tri.getPerimeter());
        
        System.out.println(" TESTING RESIZE ");
        circle.resize(2.0);
        System.out.println("After resize: " + circle);
        System.out.println("New area: " + circle.getArea());
        
        System.out.println(" TESTING EXCEPTION ");
        try {
            Triangle bad = new Triangle(1.0, 1.0, 3.0);
        } catch (InvalidShapeException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        System.out.println(" PRINTING AREAS");
        Shape[] shapes = {circle, rect, tri};
        printAreas(shapes);
        
        System.out.println(" LARGEST SHAPE ");
        Shape largest = largestShape(shapes);
        System.out.println("Largest: " + largest);
        System.out.println("Area: " + largest.getArea());
        
        System.out.println("--- DONE --- ");
    }
    
    public static void printAreas(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.println("Area: " + shape.getArea());
        }
    }
    
    public static Shape largestShape(Shape[] shapes) {
        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            if (shape.getArea() > largest.getArea()) {
                largest = shape;
            }
        }
        return largest;
    }
}