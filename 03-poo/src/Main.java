public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Fiat", "Duna", 2000);

        vehicle.setYear(170);

        System.out.println(vehicle.toString());

        Vehicle myCar = new Car("Toyota", "Corolla", 2021, 4);
        Vehicle motorcycle = new Motorcycle("Hola", "CBR", 2021, false);

        ((Car) myCar).start();
        ((Motorcycle) motorcycle).start();

        printVehicle(motorcycle);
        printVehicle(myCar);

        ((Car) myCar).setDoors(5);

        printVehicle(myCar);
    }

    public static void printVehicle(Vehicle car) {
        System.out.println(car.toString());
    }
}