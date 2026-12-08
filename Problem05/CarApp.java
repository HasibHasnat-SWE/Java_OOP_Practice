class Car {
    private String owner;
    private String brand;
    private final String serialNumber;
    private double fuelLevel; // in liters
    private boolean running;

    public Car(String owner, String brand, String serialNumber, double initialFuel) {
        this.owner = owner;
        this.brand = brand;
        this.serialNumber = serialNumber;
        this.fuelLevel = Math.max(0.0, initialFuel);
        this.running = false;
    }

    public void start() {
        if (this.running) {
            System.out.println(this.brand + " [" + this.serialNumber + "] is already running.");
            return;
        }
        if (this.fuelLevel <= 0) {
            System.out.println("Cannot start " + this.brand + " [" + this.serialNumber + "]: out of fuel.");
            return;
        }
        this.running = true;
        System.out.println(this.brand + " [" + this.serialNumber + "] started.");
    }

    public void stop() {
        if (!this.running) {
            System.out.println(this.brand + " [" + this.serialNumber + "] is already stopped.");
            return;
        }
        this.running = false;
        System.out.println(this.brand + " [" + this.serialNumber + "] stopped.");
    }

    public double checkFuel() {
        System.out.println("Fuel level for " + this.brand + " [" + this.serialNumber + "]: " + this.fuelLevel + " L");
        return this.fuelLevel;
    }

    public void refuel(double liters) {
        if (liters <= 0) {
            System.out.println("Refuel amount must be positive.");
            return;
        }
        this.fuelLevel += liters;
        System.out.println("Added " + liters + " L. Current fuel: " + this.fuelLevel + " L");
    }

    public void drive(double litersUsed) {
        if (!this.running) {
            System.out.println("Start the car before driving.");
            return;
        }
        if (litersUsed <= 0) {
            System.out.println("Fuel used must be positive.");
            return;
        }
        if (litersUsed >= this.fuelLevel) {
            System.out.println("Ran out of fuel after using " + this.fuelLevel + " L. Engine stopping.");
            this.fuelLevel = 0;
            this.running = false;
        } else {
            this.fuelLevel -= litersUsed;
            System.out.println("Drove using " + litersUsed + " L. Remaining fuel: " + this.fuelLevel + " L");
        }
    }

    public String getOwner() {
        return this.owner;
    }

    public void setOwner(String owner) {
        if (owner != null && !owner.isBlank()) {
            this.owner = owner;
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public boolean isRunning() {
        return this.running;
    }
}

public class CarApp {

    public static void main(String[] args) {
        Car myCar = new Car("Arafat", "Toyota", "SN-908172", 15.0);

        myCar.checkFuel();
        myCar.start();
        myCar.drive(6.5);
        myCar.checkFuel();
        myCar.refuel(10.0);
        myCar.stop();

        System.out.println("Owner: " + myCar.getOwner() + " | Brand: " + myCar.getBrand());
    }
}