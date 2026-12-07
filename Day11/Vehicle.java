interface VehicleControl{
    void start();
    void stop();
    void accelerate();
}
class Car implements VehicleControl{
    public void start(){
        System.out.println("Car started using key");
    }
    public void stop(){
        System.out.println("Car stopped using brake");
    }
    public void accelerate(){
        System.out.println("Car speed increased");
    }
}
class Bike implements VehicleControl{
    public void start(){
        System.out.println("Bike started using self start");
    }
    public void stop(){
        System.out.println("Bike stopped using hand brake");
    }
    public void accelerate(){
        System.out.println("Bike speed increased using accelerator");
    }
}
class ElectricScooter implements VehicleControl{
    public void start(){
        System.out.println("Electric Scooter started using power button");
    }
    public void stop(){
        System.out.println("Electric Scooter stopped");
    }
    public void accelerate(){
        System.out.println("Electric Scooter speed increased electronically");
    }
}
public class Vehicle{
    public static void main(String[] args){
        VehicleControl v;
        v=new Car();
        v.start();
        v.accelerate();
        v.stop();
        v=new Bike();
        v.start();
        v.accelerate();
        v.stop();
        v=new ElectricScooter();
        v.start();
        v.accelerate();
        v.stop();
    }
}