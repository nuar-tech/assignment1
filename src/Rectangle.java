public class Rectangle {

    private double width;
    private double height;
    private int id;
    private static int idGen = 1;

    // Default constructor
    public Rectangle() {
        this.width = 1.0;
        this.height = 1.0;
        this.id = idGen++;
    }

    // Constructor with parameters
    public Rectangle(double width, double height) {
        this(); // calls default constructor
        setWidth(width);
        setHeight(height);
    }

    // Getter for width
    public double getWidth() {
        return width;
    }

    // Setter for width with validation
    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be > 0");
        }
        this.width = width;
    }

    // Getter for height
    public double getHeight() {
        return height;
    }

    // Setter for height with validation
    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be > 0");
        }
        this.height = height;
    }

    // Returns area of rectangle
    public double area() {
        return width * height;
    }

    // Returns perimeter of rectangle
    public double perimeter() {
        return 2 * (width + height);
    }

    // Override toString()
    @Override
    public String toString() {
        return "Rectangle { " +
                "id=" + id +
                ", width=" + width +
                ", height=" + height +
                " }";
    }
    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 10);
        System.out.println(r);
        System.out.println("Area: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());
    }
}