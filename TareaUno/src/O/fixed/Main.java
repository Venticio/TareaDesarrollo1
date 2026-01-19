package O.fixed;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ShapeCalculator calculator = new ShapeCalculator();
        Shape circle = new Circle(10);
        Shape rectangle = new Rectangle(8, 9);

        List<Shape> shapes = new ArrayList<>();
        shapes.add(circle);
        shapes.add(rectangle);
        
        System.out.println("Total area: " + calculator.calculateTotalArea(shapes));
    }

}
