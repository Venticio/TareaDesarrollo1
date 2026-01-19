package L.fixed;

public class AreaCalculation {

    

    public static void main(String[] args) {

        Shape square = new Square(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("Area del cuadrado: " + square.calculateArea());
        System.out.println("Area del rectangulo: " + rectangle.calculateArea());


        
    }

}
