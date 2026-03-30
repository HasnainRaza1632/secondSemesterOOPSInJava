package OOPS;

import java.util.ArrayList;
import java.util.Scanner;

//Products

class Product {

    // Attribute
    private final int productId;
    private final String productName;
    private final double price;
    private int quantity;

    // constructor
    Product(int productId, String productName, double price, int quantity) {
        this.price = price;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
    }

    // Methods
    public void displayProduct() {
        System.out.println("Product ID: " + this.productId + "\nProduct Name: " + this.productName
                + "\nPrice: " + this.price + "\nQuantity: " + this.quantity);
    }

    public String getProductName(){
        return this.productName;
    }

    public void updateStock(int quantity) {
            this.quantity -= quantity;
    }

    public double getPrice() {
        return this.price;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public  int getProductId(){return this.productId;}
}

class Electronics extends Product {
    // Attributes
    private final String brand;
    private final int warranty;

    // constructor
    Electronics(int productId, String productName, double price, int quantity, String brand, int warranty) {
        super(productId, productName, price, quantity);
        this.brand = brand;
        this.warranty = warranty;
    }

    // Methods
    public void showElectronicsDetails() {
        displayProduct();
        System.out.println("Brand: " + this.brand + "\nWarranty: " + this.warranty);
    }

    public String getBrand(){return this.brand;}
    public int getWarranty(){return this.warranty;}

}

class Clothing extends Product {
    // Attributes
    private final String size;
    private final String fabricType;

    // Constructor
    Clothing(int productId, String productName, double price, int quantity, String size, String fabricType) {
        super(productId, productName, price, quantity);
        this.size = size;
        this.fabricType = fabricType;
    }

    // method
    public void showClothingDetails() {
        displayProduct();
        System.out.println("Size: " + this.size + "\nFabric Type: " + this.fabricType);
    }
}

class Grocery extends Product {
    // Attributes
    private final String expiryDate;
    private final double weight;

    // Constrtuctor

    Grocery(int productId, String productName, double price, int quantity, String expiryDate, double weight) {
        super(productId, productName, price, quantity);
        this.expiryDate = expiryDate;
        this.weight = weight;
    }

    // Attributes
    public void showGroceryDetails() {
        displayProduct();
        System.out.println("Expiry Date: " + this.expiryDate + "\nWeight: " + this.weight);
    }
}

// Payment

interface Payment {

    void pay(double amount);

    void refund(double amount);

}

class CreditCardPayment implements Payment {
    // Attributes

    private final String cardHolder;
    private final long cardNumber;
    private final String bankName;

    //Constrtutor
    CreditCardPayment(String cardHolder , long cardNumber , String bankName){
        this.bankName = bankName ;
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
    }
    // Methods

    public void pay(double amount) {
        System.out.println("Payment of" + amount + "processed using Credit Card.");
    }

    public void refund(double amount) {
        System.out.println("refund of" + amount + "processed --> Payment method : CreditCard.");
    }

    public void showPaymentDetails() {
        System.out.println("Card Holder: " + this.cardHolder + "\nCard Number: " + this.cardNumber + "\nBank Name: "
                + this.bankName);
    }
}

class CashPayment implements Payment {
    // Attributes
    private final String receiverName;
    private final String location;

    //Constructor

    CashPayment(String receiverName , String location){
        this.receiverName = receiverName;
        this.location = location;
    }
    // Methods

    public void pay(double amount) {
        System.out.println("Payment of" + amount + "processed using Cash Payment.");
    }

    public void refund(double amount) {
        System.out.println("refund of" + amount + "processed --> Payment method : Cash.");
    }

    public void showPaymentDetails() {
        System.out.println("Reciver Name: " + this.receiverName + "\nLocation: " + this.location);
    }

}

// Order

class Order {
    // Attributes
    private final int orderId;
    private final Product product;
    private final int quantity;
    private double totalPrice;

    // Constrtuctor

    Order(int orderId, Product product, int quantity) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }

    // Methods

    public double getTotalPrice(){return product.getPrice() * this.quantity;}
    public void calculateTotal() {
        this.totalPrice = getTotalPrice();
        System.out.println("Total Price: " + this.totalPrice);
    }

    public void placeOrder() {
        if (this.quantity <= product.getQuantity()) {
            product.updateStock(this.quantity);
            System.out.println("Stock Left: " + product.getQuantity());
            System.out.println("Order placed successfully");

        } else {
            System.out.println("not enough stock.");
        }
    }

    public void showOrderDetails() {
        System.out.println("Order ID: " + this.orderId + "\nProduct Name: " + product.getProductName() + "\nProduct Price: " + product.getPrice()
                + "\nQuantity: " + this.quantity + "\nTotal Price: " + getTotalPrice());
    }
}

public class OnlineShoppingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        // Lists to store different product types
        ArrayList<Electronics> electronicsList = new ArrayList<>();
        ArrayList<Clothing> clothingList = new ArrayList<>();
        ArrayList<Grocery> groceryList = new ArrayList<>();
        ArrayList<Order> ordersList = new ArrayList<>();
        ArrayList<CreditCardPayment> creditCardPayments = new ArrayList<>();
        ArrayList<CashPayment> cashPayments = new ArrayList<>();

        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1 Create Products");
            System.out.println("2 Display Products");
            System.out.println("3 User selects a product");
            System.out.println("4 Create Order");
            System.out.println("5 Calculate total price");
            System.out.println("6 Choose payment method");
            System.out.println("7 Pay for order");
            System.out.println("8 Show order summary");
            System.out.println("0 Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1: 
                    System.out.println("\n--- CREATE PRODUCT ---");
                    System.out.println("Select Product Type:");
                    System.out.println("1) Electronics");
                    System.out.println("2) Clothing");
                    System.out.println("3) Grocery");
                    System.out.print("Enter choice: ");

                    int productType = sc.nextInt();
                    sc.nextLine(); 

                    switch (productType) {
                        case 1: // Electronics
                            System.out.println("\n--- Add Electronics ---");

                            System.out.print("Enter Product ID: ");
                            int eId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Product Name: ");
                            String eName = sc.nextLine();

                            System.out.print("Enter Price: ");
                            double ePrice = sc.nextDouble();
                            sc.nextLine();

                            System.out.print("Enter Stock Quantity: ");
                            int eStock = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Brand: ");
                            String eBrand = sc.nextLine();

                            System.out.print("Enter Warranty (months): ");
                            int eWarranty = sc.nextInt();
                            sc.nextLine();

                            Electronics electronics = new Electronics(eId, eName, ePrice, eStock, eBrand, eWarranty);
                            electronicsList.add(electronics);
                            System.out.println("✓ Electronics product added successfully!");
                            break;

                        case 2: // Clothing
                            System.out.println("\n--- Add Clothing ---");

                            System.out.print("Enter Product ID: ");
                            int cId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Product Name: ");
                            String cName = sc.nextLine();

                            System.out.print("Enter Price: ");
                            double cPrice = sc.nextDouble();
                            sc.nextLine();

                            System.out.print("Enter Stock Quantity: ");
                            int cStock = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Size (S/M/L/XL): ");
                            String cSize = sc.nextLine();

                            System.out.print("Enter Fabric Type: ");
                            String cFabric = sc.nextLine();

                            Clothing clothing = new Clothing(cId, cName, cPrice, cStock, cSize, cFabric);
                            clothingList.add(clothing);
                            System.out.println("✓ Clothing product added successfully!");
                            break;

                        case 3: // Grocery
                            System.out.println("\n--- Add Grocery ---");

                            System.out.print("Enter Product ID: ");
                            int gId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Product Name: ");
                            String gName = sc.nextLine();

                            System.out.print("Enter Price: ");
                            double gPrice = sc.nextDouble();
                            sc.nextLine();

                            System.out.print("Enter Stock Quantity: ");
                            int gStock = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Expiry Date (YYYY-MM-DD): ");
                            String gExpiry = sc.nextLine();

                            System.out.print("Enter Weight (kg): ");
                            double gWeight = sc.nextDouble();
                            sc.nextLine();

                            Grocery grocery = new Grocery(gId, gName, gPrice, gStock, gExpiry, gWeight);
                            groceryList.add(grocery);
                            System.out.println("Grocery product added successfully!");
                            break;

                        default:
                            System.out.println("Invalid product type!");
                    }
                    break;

                case 2: // Display Products
                    System.out.println("\n--- DISPLAY ALL PRODUCTS ---");

                    // Display Electronics
                    if (!electronicsList.isEmpty()) {
                        System.out.println("\n ELECTRONICS:");
                        for (int i = 0; i < electronicsList.size(); i++) {
                            System.out.println("\n----- Product " + (i + 1) + " -----");
                            electronicsList.get(i).showElectronicsDetails();
                        }
                    } else {
                        System.out.println("\n No Electronics products available.");
                    }

                    // Display Clothing
                    if (!clothingList.isEmpty()) {
                        System.out.println("\n CLOTHING:");
                        for (int i = 0; i < clothingList.size(); i++) {
                            System.out.println("\n----- Product " + (i + 1) + " -----");
                            clothingList.get(i).showClothingDetails();
                        }
                    } else {
                        System.out.println("\n No Clothing products available.");
                    }

                    // Display Grocery
                    if (!groceryList.isEmpty()) {
                        System.out.println("\n GROCERY:");
                        for (int i = 0; i < groceryList.size(); i++) {
                            System.out.println("\n----- Product " + (i + 1) + " -----");
                            groceryList.get(i).showGroceryDetails();
                        }
                    } else {
                        System.out.println("\n No Grocery products available.");
                    }
                    break;

                case 3: // User selects a product
                    System.out.println("\n--- SELECT A PRODUCT ---");
                    System.out.println("Select Category:");
                    System.out.println("1) Electronics");
                    System.out.println("2) Clothing");
                    System.out.println("3) Grocery");
                    System.out.print("Enter choice: ");

                    int selectCategory = sc.nextInt();
                    sc.nextLine();

                    switch (selectCategory) {
                        case 1: // Electronics
                            if (electronicsList.isEmpty()) {
                                System.out.println("No Electronics available!");
                                break;
                            }
                            System.out.println("\nAvailable Electronics:");
                            for (int i = 0; i < electronicsList.size(); i++) {
                                System.out.println((i + 1) + ". " + electronicsList.get(i).getProductName() +
                                        " - $" + electronicsList.get(i).getPrice());
                            }
                            System.out.print("Select product number: ");
                            int eChoice = sc.nextInt();
                            if (eChoice > 0 && eChoice <= electronicsList.size()) {
                                System.out.println("\n Selected Product Details:");
                                electronicsList.get(eChoice - 1).showElectronicsDetails();
                            }
                            break;

                        case 2: // Clothing
                            if (clothingList.isEmpty()) {
                                System.out.println("No Clothing available!");
                                break;
                            }
                            System.out.println("\nAvailable Clothing:");
                            for (int i = 0; i < clothingList.size(); i++) {
                                System.out.println((i + 1) + ". " + clothingList.get(i).getProductName() +
                                        " - $" + clothingList.get(i).getPrice());
                            }
                            System.out.print("Select product number: ");
                            int cChoice = sc.nextInt();
                            if (cChoice > 0 && cChoice <= clothingList.size()) {
                                System.out.println("\n Selected Product Details:");
                                clothingList.get(cChoice - 1).showClothingDetails();
                            }
                            break;

                        case 3: // Grocery
                            if (groceryList.isEmpty()) {
                                System.out.println("No Grocery available!");
                                break;
                            }
                            System.out.println("\nAvailable Grocery:");
                            for (int i = 0; i < groceryList.size(); i++) {
                                System.out.println((i + 1) + ". " + groceryList.get(i).getProductName() +
                                        " - $" + groceryList.get(i).getPrice());
                            }
                            System.out.print("Select product number: ");
                            int gChoice = sc.nextInt();
                            if (gChoice > 0 && gChoice <= groceryList.size()) {
                                System.out.println("\n Selected Product Details:");
                                groceryList.get(gChoice - 1).showGroceryDetails();
                            }
                            break;

                        default:
                            System.out.println("Invalid category!");
                    }
                    break;

                case 4: // Create Order
                    System.out.println("\n--- CREATE ORDER ---");
                    System.out.println("1)Electronics\n2)Clothing\n3)Grocery\nEnter your choice: ");
                    int oChoice = sc.nextInt();

                    switch (oChoice) {
                        case 1: // Electronics
                            if (electronicsList.isEmpty()) {
                                System.out.println("No Electronics available!");
                                break;
                            }
                            System.out.println("\nAvailable Electronics:");
                            for (int i = 0; i < electronicsList.size(); i++) {
                                System.out.println((i + 1) + ". " + electronicsList.get(i).getProductName() +
                                        " - $" + electronicsList.get(i).getPrice());
                            }
                            System.out.print("Order product number: ");
                            int eChoice = sc.nextInt();
                            if (eChoice > 0 && eChoice <= electronicsList.size()) {
                                System.out.println("\n Selected Product Details:");
                                electronicsList.get(eChoice - 1).showElectronicsDetails();
                                System.out.println("Enter product quantity: ");
                                int quantity = sc.nextInt();
                                Product selectedProduct = electronicsList.get(eChoice-1);
                                Order order = new Order(electronicsList.get(eChoice-1).getProductId() ,selectedProduct, quantity);
                                ordersList.add(order);
                                ordersList.get(ordersList.size() - 1 ).placeOrder();
                                ordersList.get(ordersList.size() - 1 ).showOrderDetails();
                            }
                            break;

                        case 2: // Clothing
                            if (clothingList.isEmpty()) {
                                System.out.println("No Clothing available!");
                                break;
                            }
                            System.out.println("\nAvailable Clothing:");
                            for (int i = 0; i < clothingList.size(); i++) {
                                System.out.println((i + 1) + ". " + clothingList.get(i).getProductName() +
                                        " - $" + clothingList.get(i).getPrice());
                            }
                            System.out.print("Select product number: ");
                            int cChoice = sc.nextInt();
                            if (cChoice > 0 && cChoice <= clothingList.size()) {
                                System.out.println("\n Selected Product Details:");
                                clothingList.get(cChoice - 1).showClothingDetails();
                                System.out.println("Enter product quantity: ");
                                int quantity = sc.nextInt();
                                Product selectedProduct = clothingList.get(cChoice-1);
                                Order order = new Order(clothingList.get(cChoice-1).getProductId() ,selectedProduct, quantity);
                                ordersList.add(order);
                                ordersList.get(ordersList.size() - 1 ).placeOrder();
                                ordersList.get(ordersList.size() - 1 ).showOrderDetails();
                            }
                            break;

                        case 3: // Grocery
                            if (groceryList.isEmpty()) {
                                System.out.println("No Grocery available!");
                                break;
                            }
                            System.out.println("\nAvailable Grocery:");
                            for (int i = 0; i < groceryList.size(); i++) {
                                System.out.println((i + 1) + ". " + groceryList.get(i).getProductName() +
                                        " - $" + groceryList.get(i).getPrice());
                            }
                            System.out.print("Select product number: ");
                            int gChoice = sc.nextInt();
                            if (gChoice > 0 && gChoice <= groceryList.size()) {
                                System.out.println("\n Selected Product Details:");
                                groceryList.get(gChoice - 1).showGroceryDetails();
                                System.out.println("Enter product quantity: ");
                                int quantity = sc.nextInt();
                                Product selectedProduct = groceryList.get(gChoice-1);
                                Order order = new Order(groceryList.get(gChoice-1).getProductId() ,selectedProduct, quantity);
                                ordersList.add(order);
                                ordersList.get(ordersList.size() - 1 ).placeOrder();
                                ordersList.get(ordersList.size() - 1 ).showOrderDetails();
                            }
                            break;

                        default:
                            System.out.println("Invalid category!");
                    }

                    break;

                case 5: // Calculate total price
                    System.out.println("\n--- CALCULATE TOTAL ---");
                    double  totalPrice = 0;
                    for (int i = 0 ; i < ordersList.size(); i++){
                         totalPrice = ordersList.get(i).getTotalPrice();
                    }
                    System.out.println("Total price: " +  totalPrice);
                    break;

                case 6: // Choose payment method
                    System.out.println("\n--- PAYMENT METHOD ---");
                    System.out.print("1)CreditCard\n2)Cash Payment\nChoice your payment method: ");
                    int pCHoice = sc.nextInt();
                    sc.nextLine();
                    switch (pCHoice){
                        case 1:
                            System.out.print("Enter Card holder name: ");
                            String cholder = sc.nextLine();

                            System.out.print("Enter card number: ");
                            long cNumber = sc.nextBigInteger().bitCount();
                            sc.nextLine();

                            System.out.print("Enter your bank name: ");
                            String cBank = sc.nextLine();

                            CreditCardPayment creditCardPayment = new CreditCardPayment(cholder,cNumber,cBank);
                            creditCardPayments.add(creditCardPayment);
                            System.out.println("Succesfully added.");

                            break;
                        case 2 :
                            System.out.print("Enter Recevier name: ");
                            String cashname = sc.nextLine();

                            System.out.print("Enter location: ");
                            String cashlocation = sc.nextLine();

                            CashPayment cashPayment = new CashPayment(cashname,cashlocation);
                            cashPayments.add(cashPayment);
                            System.out.println("Succesfully added.");

                    }
                    break;

                case 7: // Pay for order
                    System.out.print("\n--- AVAILABLE PAYMENT METHODS ---\n");
                    //Check orders
                    if(ordersList.isEmpty()){
                        System.out.println("No orders found! Please create an order first.");
                        break;
                    }

                    //Display Available orders
                    System.out.println("\n--- CREATED ORDERS ---");
                    for (int i = 0 ; i < ordersList.size(); i++){
                        System.out.println("-------------- Order " + (i + 1) + " --------------");
                        ordersList.get(i).showOrderDetails();
                    }

                    //Select order to pay

                    System.out.print("\nSelect order number to pay: ");
                    int orderChoice = sc.nextInt();
                    sc.nextLine();

                    //order selection Check

                    if(orderChoice <= 0 || orderChoice > ordersList.size())
                    {
                        System.out.println("Invalid order selection!");
                        break;
                    }

                    Order orderselected = ordersList.get(orderChoice-1);
                    double amount = orderselected.getTotalPrice();

                    System.out.println("1)Cash Payment\n2)Credit Card\nWhich payment u want to use:");
                    int choicePayment = sc.nextInt();

                    switch (choicePayment){
                        case 1:
                            if (cashPayments.isEmpty()){
                                System.out.println("No Cash payment methods available!");
                                break;
                            }

                            for (int i = 0 ; i < cashPayments.size() ; i++){
                                System.out.println("------- " + (i +1 ) + "-------");
                                cashPayments.get(i).showPaymentDetails();
                            }

                            System.out.println("Which cash location you use: ");
                            int cPChoice = sc.nextInt();

                            if(cPChoice <= 0 || cPChoice > cashPayments.size()){
                                System.out.println("Invalid payment selection");
                                break;
                            }
                            cashPayments.get(cPChoice-1).pay(amount);

                        case 2:
                            
                            if(creditCardPayments.isEmpty()){
                                System.out.println("No Credit payment methods available!");
                                break;
                            }

                            for (int i = 0 ; i < creditCardPayments.size() ; i++){
                                System.out.println("------- " + (i +1 ) + "-------");
                                creditCardPayments.get(i).showPaymentDetails();
                            }

                            System.out.println("Which Bin you want to use: ");
                            int Bchoice = sc.nextInt();

                            if (Bchoice <= 0 || Bchoice > creditCardPayments.size()){
                                System.out.println("Invalid payment selection");
                                break;
                            }

                            creditCardPayments.get(Bchoice-1).pay(amount);
                    }
                        break;
                case 8: // Show order summary
                    System.out.println("\n--- ORDER SUMMARY ---");
                    if (ordersList.isEmpty()){
                        System.out.println("order not found!");
                        break;
                    }
                    for (int i = 0 ; i < ordersList.size() ; i++){
                        ordersList.get(i).showOrderDetails();
                    }
                    break;

                case 0: // Exit
                    System.out.println("\n Program Exit...! Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 0-9.");
            }

        } while (choice != 0);

        sc.close();
    }
}
