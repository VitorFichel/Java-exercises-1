public class Rectangle {

    private double width;
    private double height;

    public double Area() {
        return width * height;
    }

    public double Perimeter() {
        return 2 * (width + height);
    }

    public double Diagonal() {
        return Math.sqrt(Math.pow(2, width) + Math.pow(2, height));
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public String toString() {
        return String.format("AREA = %.2f\nPERIMETRO = %.2f\nDIAGONAL = %.2f", Area(), Perimeter(), Diagonal());
    }

}


