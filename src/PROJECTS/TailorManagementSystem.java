package PROJECTS;


import java.util.ArrayList;
import java.util.Scanner;

class Person {
    protected int id;
    protected String name;
    protected String phone;

    public Person(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Phone: " + phone);
    }
}

class Customer extends Person {
    private String address;

    public Customer(int id, String name, String phone, String address) {
        super(id, name, phone);
        this.address = address;
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public void display() {
        super.display();
        System.out.println("Address: " + address);
    }
}

class Tailor extends Person {
    private String specialization;

    public Tailor(int id, String name, String phone, String specialization) {
        super(id, name, phone);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}
class Measurement {
    private double chest, shoulder, sleeve, length;

    public Measurement(double chest, double shoulder, double sleeve, double length) {
        this.chest = chest;
        this.shoulder = shoulder;
        this.sleeve = sleeve;
        this.length = length;
    }

    // Getters
    public double getChest() { return chest; }
    public double getShoulder() { return shoulder; }
    public double getSleeve() { return sleeve; }
    public double getLength() { return length; }

    // Display
    public void display() {
        System.out.println("Chest: " + chest + ", Shoulder: " + shoulder +
                ", Sleeve: " + sleeve + ", Length: " + length);
    }
}

class Order {
    private int orderId;
    private Customer customer;
    private Tailor tailor;
    private Measurement measurement;
    private String dressType;
    private double price;
    private String status;

    public Order(int orderId, Customer customer, String dressType) {
        this.orderId = orderId;
        this.customer = customer;
        this.dressType = dressType;
        this.status = "Pending";
    }

    public int getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public String getCustomerName(){return this.customer.getName();}

    public void assignTailor(Tailor tailor) {
        this.tailor = tailor;
    }

    public void addMeasurement(Measurement measurement) {
        this.measurement = measurement;
    }

    public void calculatePrice() {
        if (dressType.equalsIgnoreCase("suit")) {
            price = 3000;
        } else if (dressType.equalsIgnoreCase("Shalwar Kameez")) {
            price = 2500;
        } else {
            price = 2000;
        }
    }

    public void markCompleted() {
        status = "Completed";
    }

    public void display() {
        System.out.println("Order ID: " + orderId);
        customer.display();

        if (tailor != null) {
            tailor.display();
        }

        if (measurement != null) {
            measurement.display();
        }

        System.out.println("Dress Type: " + dressType);
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }
}

class Payment{
    private int paymentId;
    private Order order;
    private double amount;
    private boolean isPaid;

    public Payment(int paymentId, Order order, double amount) {
        this.paymentId = paymentId;
        this.order = order;
        this.amount = amount;
        this.isPaid = false;
    }

    public void makePayment() {
        if (amount >= order.getPrice()) {
            isPaid = true;
            System.out.println("Payment Successful!");
        } else {
            System.out.println("Insufficient Payment!");
        }
    }

    public void display() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Amount: " + amount);
        System.out.println("Status: " + (isPaid ? "Paid" : "Unpaid"));
    }
}

public class TailorManagementSystem {
    
    public static boolean checkNumberValidation(String cutomerPhone){

        //Length checker
        if (cutomerPhone.length() <= 0 || cutomerPhone.length() < 11){
            return false;
        }

        //Digit checker
        for (int i = 1 ; i < cutomerPhone.length() ; i++){
            if(!Character.isDigit(cutomerPhone.charAt(i))){
                return false;
            }
        }
        return true;
    }
    public static void addCustomer(ArrayList<Customer> customers, Scanner sc){

        int customerId = (customers.size() + 1);
        System.out.println("Customer ID: " + customerId);
        sc.nextLine();

        System.out.print("Enter name of Customer: ");
        String customerName = sc.nextLine();

        System.out.print("Enter the phone number of customer: ");
        String cutomerPhone = sc.nextLine();

        if (!checkNumberValidation(cutomerPhone)){
            System.out.println("Invalid phone number.");
            return;
        }

        System.out.print("Enter address of cutomer: ");
        String cutomerAddress = sc.nextLine();

        Customer customer = new Customer(customerId,customerName,cutomerPhone,cutomerAddress);
        customers.add(customer);

        System.out.println(customer.getName() + " customer added Successfully");

    }

    public static void addTailor( ArrayList<Tailor> tailors, Scanner sc){

        int tailorID = tailors.size() + 1 ;
        System.out.println("Tailor ID: " + tailorID);
        sc.nextLine();

        System.out.print("Enter the name of tailor: ");
        String tailorName = sc.nextLine();

        System.out.print("Enter the phone number of tailor: ");
        String tailorPhone = sc.nextLine();
        if (!checkNumberValidation(tailorPhone)){
            System.out.println("Invalid phone number.");
            return;
        }

        System.out.print("Enter the specailization of tailor: ");
        String tailorSpecilization = sc.nextLine();

        Tailor tailor = new Tailor(tailorID , tailorName , tailorPhone , tailorSpecilization);

        tailors.add(tailor);
        System.out.println(tailor.getName() + " Tailor is added Successfully.");
    }

    public static void createOrder(ArrayList <Customer> customers,ArrayList<Order> orders,Scanner sc){

        int orderID = orders.size() + 1 ;
        System.out.println("Order ID: " + orderID);

        //Display customer

        if(customers.isEmpty()){
            System.out.println("customers not found!");
            return;
        }

        for (int i = 0 ; i < customers.size() ; i++ ){
            System.out.println((i + 1 ) + ") " + customers.get(i).getName());
        }

        System.out.print("Enter the customer: ");
        int customerChoice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the type of dress: ");
        String typeOfDress = sc.nextLine();

        Order order = new Order(orderID,customers.get(customerChoice-1),typeOfDress);
        orders.add(order);
        order.calculatePrice();
        System.out.println(customers.get(customerChoice-1).getName() + " Order is Added Successfully.");
    }

    public static void addMeasurements(ArrayList<Order> orders , Scanner sc){
        //Display orders
        if (orders.isEmpty()){
            System.out.println("order not found!");
            return;
        }
        for (int i = 0 ; i < orders.size() ; i++){
            System.out.println((i+1) + ") Customer name: " + orders.get(i).getCustomerName());
        }

        System.out.print("Enter the Customer: ");
        int measurementChoice = sc.nextInt();

        if(measurementChoice <= 0 || measurementChoice > orders.size()){
            System.out.println("Invalid customer Entered!");
            return;
        }

        System.out.print("Enter the measurement of chest: ");
        double measurementChest = sc.nextDouble();

        System.out.print("Enter the measurement of shoulder: ");
        double measurementShoulder = sc.nextDouble();

        System.out.print("Enter the measurement of sleeve: ");
        double measurementSleeve = sc.nextDouble();

        System.out.print("Enter the measurement of length: ");
        double measurementLength = sc.nextDouble();

        Measurement measurement = new Measurement(measurementChest,measurementShoulder,measurementSleeve,measurementLength);
        orders.get(measurementChoice-1).addMeasurement(measurement);

        System.out.println(orders.get(measurementChoice-1).getCustomerName() + " Measurement Successfully added.");

    }

    public static void assignTailor(ArrayList<Order> orders,ArrayList <Tailor> tailors, Scanner sc){
        if (orders.isEmpty()){
            System.out.println("Orders not found!");
            return;
        }
        if(tailors.isEmpty()){
            System.out.println("Tailor not found!");
            return;
        }

        //Display order
        for (int i = 0 ; i < orders.size() ; i++){
            System.out.println((i+1) + ") Customer name: " + orders.get(i).getCustomerName());
        }

        System.out.print("Choice Customer: ");
        int customerChoice = sc.nextInt();

        if(customerChoice <= 0 || customerChoice > orders.size()){
            System.out.println("Invalid customer Entered!");
            return;
        }


        //Display tailor
        System.out.println("Which tailor you want Assign to " + orders.get(customerChoice-1).getCustomerName());

        for (int i = 0 ; i < tailors.size() ; i++){
            System.out.println((i+1) + ") Tailor name: " + tailors.get(i).getName());
        }

        System.out.print("Choice tailor: ");
        int tailorChoice = sc.nextInt();

        if(tailorChoice <= 0 || tailorChoice > tailors.size()){
            System.out.println("Invalid tailor Entered!");
            return;
        }

        Tailor chosedTailor = tailors.get(tailorChoice-1);
        orders.get(customerChoice-1).assignTailor(chosedTailor);
        System.out.println(chosedTailor.getName() + " is Successfully assigned to " + orders.get(customerChoice-1).getCustomerName());
    }

    public static void calculatePrice(ArrayList<Order> orders, Scanner sc){
        if(orders.isEmpty()){
            System.out.println("Order not found!");
            return;
        }

        //Display orders

        for (int i = 0 ; i < orders.size() ; i++){
            System.out.println((i+1) + ") " + orders.get(i).getCustomerName());
        }

        System.out.print("which customer total price you want to see: ");
        int priceCustomer = sc.nextInt();

        if(priceCustomer <= 0 || priceCustomer > orders.size()){
            System.out.println("Invalid customer entered!");
        }

        orders.get(priceCustomer-1).calculatePrice();
        System.out.println("Customer name: " + orders.get(priceCustomer-1).getCustomerName());
        System.out.println("Total price: " + orders.get(priceCustomer-1).getPrice());

    }

    public static void viewOrder(ArrayList<Order> order){
        if(order.isEmpty()){
            System.out.println("Order is not found!");
            return;
        }

        //Display all orders
        for (int i = 0 ; i < order.size() ; i++){
            order.get(i).display();
            System.out.println();
        }
    }

    public static void makeTranscations(ArrayList<Order> orders , Scanner sc){
        if(orders.isEmpty()){
            System.out.println("Order is not found!");
            return;
        }

        //Display all orders

        for(int i = 0 ; i < orders.size() ; i++){
            System.out.print((i+1) + ") ");
            orders.get(i).display();
        }

        System.out.print("Which order payment you want to pay? " );
        int PaymentChoice = sc.nextInt();

        if (PaymentChoice <= 0 || PaymentChoice > orders.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        Order selectedOrder = orders.get(PaymentChoice-1);

        System.out.print("Payment Transcation ID: ");
        int PaymentID = sc.nextInt();

        System.out.print("Enter amount: ");
        double amountPaid = sc.nextDouble();

        Payment pay = new Payment(PaymentID,selectedOrder,amountPaid);
        pay.makePayment();
        selectedOrder.markCompleted();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        //Array lists

        ArrayList<Customer> customers = new ArrayList<>();
        ArrayList<Tailor> tailors = new ArrayList<>();
        ArrayList<Order> orders = new ArrayList<>();

        do {
            System.out.print("1) Add Customer\n"+"2) Add Tailor\n"+"3) Create Order\n"
                    +"4) Add Measurement\n" +"5) Assign Tailor\n" +"6) Calculate Price\n"
                    +"7) Make Payment\n" +"8) View Orders\n" +"0) Exit\nEnter any number from (0 to 9): ");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    addCustomer(customers,sc);
                    break;
                case 2:
                    addTailor(tailors,sc);
                    break;
                case 3:
                    createOrder(customers,orders,sc);
                    break;
                case 4:
                    addMeasurements(orders,sc);
                    break;
                case 5:
                    assignTailor(orders,tailors,sc);
                    break;
                case 6:
                    calculatePrice(orders,sc);
                    break;
                case 7:
                    makeTranscations(orders,sc);
                    break;
                case 8:
                    viewOrder(orders);
                    break;
                case 0:
                    System.out.print("Exit.....");
                    break;
                default:
                        System.out.print("Invalid input");
            }
        }while(choice != 0);
    }
}
