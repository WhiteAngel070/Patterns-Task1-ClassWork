public class Car extends Vehicle {
    private int doors;
    private String transmissionType;

    public Car(String brand, String model, int year, int doors, String transmissionType) {
        super(brand, model, year);
        this.doors = doors;
        this.transmissionType = transmissionType;
    }

    @Override
    public String toString() {
        return "Car {" +
                "doors = " + doors +
                ", transmissionType = '" + transmissionType + '\'' +
                '}';
    }
}