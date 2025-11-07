public class AreaCalculator implements ShapeVisitor {
    private double totalArea = 0;

    @Override
    public void visit(Circle circle) {
        double area = Math.PI * circle.getRadius() * circle.getRadius();
        totalArea += area;
        printArea(circle.getName(), area);
    }

    @Override
    public void visit(Rectangle rectangle) {
        double area = rectangle.getWidth() * rectangle.getHeight();
        totalArea += area;
        printArea(rectangle.getName(), area);
    }

    @Override
    public void visit(Triangle triangle) {
        double area = (triangle.getBase() * triangle.getHeight()) / 2;
        totalArea += area;
        printArea(triangle.getName(), area);
    }

    private void printArea(String name, double area) {
        System.out.printf(" Area '%s' : %.2f%n", name ,area);
    }
    public double getTotalArea() {
        return totalArea;
    }
}
