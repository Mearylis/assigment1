public class Car {
    private final int seats;
    private final String engine;
    private final boolean hasGPS;
    private final boolean hasTripComputer;
    private final String transmission;
    private final String color;

    private Car(Builder builder) {
        this.seats = builder.seats;
        this.engine = builder.engine;
        this.hasGPS = builder.hasGPS;
        this.hasTripComputer = builder.hasTripComputer;
        this.transmission = builder.transmission;
        this.color = builder.color;
    }


    public int getSeats() { return seats; }
    public String getEngine() { return engine; }
    public boolean hasGPS() { return hasGPS; }
    public boolean hasTripComputer() { return hasTripComputer; }
    public String getTransmission() { return transmission; }
    public String getColor() { return color; }

    @Override
    public String toString() {
        return String.format("Car[seats=%d, engine=%s, GPS=%s, TripComputer=%s, transmission=%s, color=%s]",
                seats, engine, hasGPS, hasTripComputer, transmission, color);
    }


    public static class Director {
        public Car constructSportsCar(Builder builder) {
            return builder.setSeats(2)
                    .setEngine("V8 Turbo")
                    .setGPS(true)
                    .setTripComputer(true)
                    .setTransmission("Manual")
                    .setColor("Red")
                    .build();
        }

        public Car constructFamilyCar(Builder builder) {
            return builder.setSeats(7)
                    .setEngine("V6 Hybrid")
                    .setGPS(true)
                    .setColor("Blue")
                    .build();
        }

        public Car constructLuxuryCar(Builder builder) {
            return builder.setSeats(4)
                    .setEngine("V12")
                    .setGPS(true)
                    .setTripComputer(true)
                    .setTransmission("Automatic")
                    .setColor("Black")
                    .build();
        }
    }


    public static class Builder {
        private int seats = 5;
        private String engine = "Standard";
        private boolean hasGPS = false;
        private boolean hasTripComputer = false;
        private String transmission = "Automatic";
        private String color = "White";

        Builder setSeats(int seats) {
            validatePositive(seats, "Seats");
            this.seats = seats;
            return this;
        }

        Builder setEngine(String engine) {
            validateNotNull(engine, "Engine");
            this.engine = engine;
            return this;
        }

        Builder setGPS(boolean hasGPS) {
            this.hasGPS = hasGPS;
            return this;
        }

        Builder setTripComputer(boolean hasTripComputer) {
            this.hasTripComputer = hasTripComputer;
            return this;
        }

        Builder setTransmission(String transmission) {
            validateNotNull(transmission, "Transmission");
            this.transmission = transmission;
            return this;
        }

        Builder setColor(String color) {
            validateNotNull(color, "Color");
            this.color = color;
            return this;
        }

        public Car build() {
            validateCarConfiguration();
            return new Car(this);
        }

        private void validatePositive(int value, String fieldName) {
            if (value <= 0) {
                throw new IllegalArgumentException(fieldName + " must be positive");
            }
        }

        private void validateNotNull(Object value, String fieldName) {
            if (value == null) {
                throw new IllegalArgumentException(fieldName + " cannot be null");
            }
        }

        private void validateCarConfiguration() {
            validatePositive(seats, "Seats");
            validateNotNull(engine, "Engine");
            validateNotNull(transmission, "Transmission");
            validateNotNull(color, "Color");
        }
    }
}