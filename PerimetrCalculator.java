public class PerimetrCalculator implements ShapeVisitor {
    private double totalPerimetr = 0;

    @Override
    public void visit(Circle circle) {
        double perimetr = 2 * Math.PI * circle.getRadius();
        totalPerimetr = totalPerimetr + perimetr;
        printPerimetr(circle.getName(), perimetr);
    }

    @Override
    public void visit(Rectangle rectangle) {
        double perimetr = 2 * (rectangle.getWidth() + rectangle.getHeight());
        totalPerimetr += perimetr;
        printPerimetr(rectangle.getName(), perimetr);
    }

    @Override
    public void visit(Triangle triangle) {
         double side = Math.sqrt(
                 Math.pow(triangle.getBase() / 2, 2) + Math.pow(triangle.getHeight(), 2)
         );
         double perimetr = triangle.getBase() + 2 * side;
         totalPerimetr += perimetr;
         printPerimetr(triangle.getName(), perimetr);
    }
    private void printPerimetr(String name, double perimetr) {
        System.out.printf("Perimetr '%s' : %.2f\n", name, perimetr);
    }
    public double getTotalPerimetr() {
        return totalPerimetr;
    }
}
