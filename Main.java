import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Calculator of geometrical shapes");

        List<Shape> shapes = createShapes();
        showShapes(shapes);
        calculateAreas(shapes);
        calculatePerimetrs(shapes);
    }
    private static List<Shape> createShapes() {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5.0, "Ball"));
        shapes.add(new Rectangle("Door", 4.0, 8.0));
        shapes.add(new Triangle("Samsa", 6.0, 4.0));
        return shapes;
    }
    private static void showShapes(List<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println(" " + shape);
        }
        System.out.println();
    }

    private static void calculateAreas(List<Shape> shapes) {
        System.out.println("Calculating areas:");
        AreaCalculator areaCalc = new AreaCalculator();
        for (Shape shape : shapes) {
            shape.accept(areaCalc);
        }
        System.out.printf("Total area: %.2f%n%n", areaCalc.getTotalArea());
    }
    private static void calculatePerimetrs(List<Shape> shapes) {
        System.out.println("Calculating perimetrs:");
        PerimetrCalculator perimetrCalc = new PerimetrCalculator();
        for (Shape shape : shapes) {
            shape.accept(perimetrCalc);
        }
        System.out.printf("Total perimetr: %.2f%n", perimetrCalc.getTotalPerimetr());
    }
}