package Ex8_2;

public class Main {
    static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car("Toyota",120),
                new Bike("Yamaha",80)
        };
        for (Vehicle vehicle : vehicles){
            vehicle.start();
            vehicle.displayInfo();
        }
    }
}
