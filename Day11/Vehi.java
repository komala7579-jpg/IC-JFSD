class Vehicle{
    int vehicleNumber;
    String brand;
    double rentalPrice;
    Vehicle(int vehicleNumber,String brand,double rentalPrice){
        this.vehicleNumber=vehicleNumber;
        this.brand=brand;
        this.rentalPrice=rentalPrice;
    }
}
class Car extends Vehicle{
    int seats;
    Car(int vehicleNumber,String brand,double rentalPrice,int seats){
        super(vehicleNumber,brand,rentalPrice);
        this.seats=seats;
    }
    void calculateRent(int days){
        System.out.println("Car Rental Charges: "+(rentalPrice*days));
    }
    void display(){
        System.out.println("Vehicle Number: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Rental Price: "+rentalPrice);
        System.out.println("Seats: "+seats);
    }
}
class Bike extends Vehicle{
    String bikeType;
    Bike(int vehicleNumber,String brand,double rentalPrice,String bikeType){
        super(vehicleNumber,brand,rentalPrice);
        this.bikeType=bikeType;
    }
    void calculateRent(int days){
        System.out.println("Bike Rental Charges: "+(rentalPrice*days));
    }
    void display(){
        System.out.println("Vehicle Number: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Rental Price: "+rentalPrice);
        System.out.println("Bike Type: "+bikeType);
    }
}
class Bus extends Vehicle{
    int capacity;
    Bus(int vehicleNumber,String brand,double rentalPrice,int capacity){
        super(vehicleNumber,brand,rentalPrice);
        this.capacity=capacity;
    }
    void calculateRent(int days){
        System.out.println("Bus Rental Charges: "+(rentalPrice*days));
    }
    void display(){
        System.out.println("Vehicle Number: "+vehicleNumber);
        System.out.println("Brand: "+brand);
        System.out.println("Rental Price: "+rentalPrice);
        System.out.println("Capacity: "+capacity);
    }
}
public class Vehi{
    public static void main(String[] args){
        Car c1=new Car(101,"Toyota",2000,5);
        Bike b1=new Bike(102,"Honda",500,"Sports");
        Bus bus1=new Bus(103,"Volvo",5000,50);
        System.out.println("Car Details");
        c1.display();
        c1.calculateRent(3);
        System.out.println("Bike Details");
        b1.display();
        b1.calculateRent(2);
        System.out.println("Bus Details");
        bus1.display();
        bus1.calculateRent(4);
    }
}