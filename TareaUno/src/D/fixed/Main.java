package D.fixed;

public class Main {

    public static void main(String[] args) {
        Car gasolineCar = new Car(new GasolineEngine());
        gasolineCar.startCar();

        Car electricCar = new Car(new ElectricEngine());
        electricCar.startCar();
    }

}
