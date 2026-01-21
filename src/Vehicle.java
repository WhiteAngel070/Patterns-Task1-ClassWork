public abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void startEngine(){
        System.out.println(brand + " " + model + ": Двигатель заведен");
    }

    public void stopEngine(){
        System.out.println(brand + " " + model + ": Двигатель заглушен");
    }

    public String getInfo() {
        return "Транспорт: " +
                "Бренд '" + brand + '\'' +
                ", модель '" + model + '\'' +
                ", год " + year;
    }
}
