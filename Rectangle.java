public class Rectangle implements Shape {
    private String name;
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        this.name = name;
        this.width = width;
        this.height = height;
    }


    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getName() {
        return name;
    }
    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format("Rectangle '%s' (%.1f x %.1f)", name, width, height);
    }
}
