public class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException("Width and height must be positive");
        }
        this.width = width;
        this.height = height;
        this.color = "white";
        this.filled = false;
    }
    
    public Rectangle(String color, boolean filled, double width, double height) {
        super(color, filled);
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException("Width and height must be positive");
        }
        this.width = width;
        this.height = height;
    }
    
    public double getArea() {
        return width * height;
    }
    
    public double getPerimeter() {
        return 2 * (width + height);
    }
    
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Factor must be positive");
        }
        this.width = this.width * factor;
        this.height = this.height * factor;
    }
    
    public String toString() {
        return "Rectangle[width=" + width + ", height=" + height + ", color=" + color + ", filled=" + filled + "]";
    }
}