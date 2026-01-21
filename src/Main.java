public class Main {
    public static void main(String[] args) {
        Vehicle car1 = new Car("Toyota", "Camry", 2020, 4, "Automatic");
        Vehicle car2 = new Car("Subaru", "Forestser", 2025, 4, "Automatic");
        Vehicle car3 = new Car("Honda", "Element", 2005, 2, "Automatic");

        Vehicle motorcycle1 = new Motorcycle("Kawasaki","R2", 2020, "sport bike", true);
        Vehicle motorcycle2 = new Motorcycle("Kawasaki","Ninja", 1998, "naked", false);
        Vehicle motorcycle3 = new Motorcycle("Ducati","2Lt", 2017, "sport bike", true);

        Garage garage1 = new Garage();
        Garage garage2 = new Garage();

        garage1.addVehicle(car1);
        garage1.addVehicle(motorcycle1);
        garage1.addVehicle(motorcycle3);

        garage2.addVehicle(car2);
        garage2.addVehicle(car3);
        garage2.addVehicle(motorcycle2);

        Fleet fleet = new Fleet();
        fleet.addGarage(garage1);
        fleet.addGarage(garage2);

        car1.startEngine();
        motorcycle1.startEngine();

        fleet.findVehicleByBrand("Kawasaki");

        garage1.removeVehicle(motorcycle1);
        fleet.removeGarage(garage2);
    }
}
