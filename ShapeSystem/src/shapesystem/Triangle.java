public class Triangle extends Shape {
    private double side1;
    private double side2;
    private double side3;
    
    public Triangle(double side1, double side2, double side3) {
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new InvalidShapeException("All sides must be positive");
        }
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new InvalidShapeException("Triangle inequality violated");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        this.color = "white";
        this.filled = false;
    }
    
    public Triangle(String color, boolean filled, double side1, double side2, double side3) {
        super(color, filled);
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new InvalidShapeException("All sides must be positive");
        }
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new InvalidShapeException("Triangle inequality violated");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    
    public double getArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    
    public double getPerimeter() {
        return side1 + side2 + side3;
    }
    
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Factor must be positive");
        }
        this.side1 = this.side1 * factor;
        this.side2 = this.side2 * factor;
        this.side3 = this.side3 * factor;
    }
    
    public String toString() {
        return "Triangle[sides=" + side1 + "," + side2 + "," + side3 + ", color=" + color + ", filled=" + filled + "]";
    }
}