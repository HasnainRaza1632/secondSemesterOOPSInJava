package OOPS.inheritance;

class Vehicle {

    //Attributes

    public int vehicleId;
    public String brand;
    public int model;
    public double price;

    //Constructor 

    Vehicle(int vehicleId , String brand , int model , double price){
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.price = price;
        this.model = model ;
    }

    //methods
    public void displayVehicleInfo(){
        System.out.println("VehicleID: " + this.vehicleId + "\nBrand: " + this.brand
            + "\nModel: " + this.model + "\nPrice: " + this.price
        );
    }

    public void startVehicle(){
        System.out.println("Vehicle Starts.....");
    }
    public void stopVehicle(){
        System.out.println("Vehicle Stops......!");
    }


}

class Car extends Vehicle {

    //Attributes 

    public int numberOfDoors;
    public String fuelType;
    public boolean isAutomatic;

    //construtor

    Car(int vehicleId , String brand , int model , double price , int numberOfDoors , String fuelType , boolean isAutomatic){
        super(vehicleId, brand, model, price);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        this.isAutomatic = isAutomatic;
    }

    //methods

    @Override
    public void startVehicle(){
        System.out.println("Car Starts.....");
    }
    @Override
    public void stopVehicle(){
        System.out.println("Car Stops......!");
    }

    public void showCarDetails(){
        super.displayVehicleInfo();
        System.out.println("Number of Doors: " + this.numberOfDoors 
            + "\nFuel Type: " + this.fuelType + "\nis Automatic: " + this.isAutomatic
        );
    }
}

class Bike extends Vehicle {

    //Attributes 
    public int engineCapacity;
    public boolean hasABS;
    public String bikeType;

    Bike(int vehicleId , String brand , int model , double price, int engineCapacity , boolean hasABS , String bikeType){
        super(vehicleId, brand, model, price);

        this.engineCapacity = engineCapacity;
        this.hasABS = hasABS;
        this.bikeType = bikeType;
    }

    //Methods
    @Override
    public void startVehicle(){
        System.out.println("Bike Starts.....");
    }
    @Override
    public void stopVehicle(){
        System.out.println("Bike Stops.....");
    }

    public void showBikeDetails(){
        super.displayVehicleInfo();
        System.out.println("Engine Capacity: " + this.engineCapacity + 
            "\nHas ABS: " + this.hasABS + "\nBike Type: " + this.bikeType 
        );
    }

}

class Truck extends Vehicle {

    //Attributes 

    public int loadCapacity;
    public int numberOfWheels;
    public String truckType;

    //Construtor 
    Truck(int vehicleId , String brand , int model , double price, int loadCapacity , int numberOfWheels , String truckType){
        super(vehicleId, brand, model, price);

        this.loadCapacity = loadCapacity;
        this.numberOfWheels = numberOfWheels;
        this.truckType = truckType;

    }

    @Override
    public void startVehicle(){
        System.out.println("Truck Starts.....");
    }
    
    @Override
    public void stopVehicle(){
        System.out.println("Truck Stop.....");
    }

    public void showTruckDetails(){
        super.displayVehicleInfo();
        System.out.println("Load Capacity: " + this.loadCapacity + "\nNumber of Wheels: " +
            this.numberOfWheels + "\nTruck Type: " + this.truckType
        );
    }
}
public class VehicleManagementSystem {
    public static void main(String[] args) {
        
        Car car1 = new Car(101, "Toyota", 2022, 4500000,
                4, "Petrol", true);

        System.out.println("----- Car Details -----");
        car1.showCarDetails();
        car1.startVehicle();
        car1.stopVehicle();


        
        Bike bike1 = new Bike(102, "Honda", 2023, 250000,
                150, true, "Sports");

        System.out.println("\n----- Bike Details -----");
        bike1.showBikeDetails();
        bike1.startVehicle();
        bike1.stopVehicle();

        Truck truck1 = new Truck(103, "Isuzu", 2021, 8500000,
                10000, 6, "Cargo");

        System.out.println("\n----- Truck Details -----");
        truck1.showTruckDetails();
        truck1.startVehicle();
        truck1.stopVehicle();

    }
}
