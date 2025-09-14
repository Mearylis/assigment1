public class Main {
    public static void main(String[] args) {
        Car.Director director = new Car.Director();
        Car.Builder builder = new Car.Builder();
        Car sportsCar = director.constructSportsCar(builder);
        Car familyCar = director.constructFamilyCar(builder);
        Car luxuryCar = director.constructLuxuryCar(builder);
        Car defaultCar = new Car.Builder().build();

        displayCarDetails(sportsCar);
        displayCarDetails(familyCar);
        displayCarDetails(luxuryCar);
        displayCarDetails(defaultCar);
    }

    private static void displayCarDetails(Car car) {
        System.out.println("Car Details:");
        System.out.println("Seats: " + car.getSeats());
        System.out.println("Engine: " + car.getEngine());
        System.out.println("GPS: " + car.hasGPS());
        System.out.println("Trip Computer: " + car.hasTripComputer());
        System.out.println("Transmission: " + car.getTransmission());
        System.out.println("Color: " + car.getColor());
        System.out.println("Full toString: " + car);
        System.out.println("---");
    }
}