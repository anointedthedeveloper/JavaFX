package Session8;

interface Vehicle {
    void move();
}

class Car implements Vehicle {
    @Override
    public void move() {
        System.out.println("Inside Car::move() method.");
    }
}

class Truck implements Vehicle {
    @Override
    public void move() {
        System.out.println("Inside Truck::move() method.");
    }
}

class VehicleFactory {
    public Vehicle getVehicle(String vehicleType) {
        if (vehicleType == null) return null;
        if (vehicleType.equalsIgnoreCase("Car")) return new Car();
        else if (vehicleType.equalsIgnoreCase("Truck")) return new Truck();
        return null;
    }
}

public class FactoryPatternExample {
    public static void main(String[] args) {
        VehicleFactory vehicleFactory = new VehicleFactory();

        Vehicle carObj = vehicleFactory.getVehicle("Car");
        carObj.move();

        Vehicle truckObj = vehicleFactory.getVehicle("Truck");
        truckObj.move();
    }
}
