public class Triangle implements Shape {
    private String name;
    private double base;
    private double height;

    public Triangle(String name, double base, double height) {
        this.name = name;
        this.base = base;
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
    public double getBase() {
        return base;
    }
    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format("Triangle '%s' (%.1f x %.1f)", name, base, height);
    }
}
