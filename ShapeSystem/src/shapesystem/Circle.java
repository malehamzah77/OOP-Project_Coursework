public class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        if (radius <= 0) {
            throw new InvalidShapeException("Radius must be positive");
        }
        this.radius = radius;
        this.color = "white";
        this.filled = false;
    }
    
    public Circle(String color, boolean filled, double radius) {
        super(color, filled);
        if (radius <= 0) {
            throw new InvalidShapeException("Radius must be positive");
        }
        this.radius = radius;
    }
    
    public double getArea() {
        return 3.14159 * radius * radius;
    }
    
    public double getPerimeter() {
        return 2 * 3.14159 * radius;
    }
    
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Factor must be positive");
        }
        this.radius = this.radius * factor;
    }
    
    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + ", filled=" + filled + "]";
    }
}