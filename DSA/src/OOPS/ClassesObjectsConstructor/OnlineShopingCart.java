package OOPS.ClassesObjectsConstructor;

class Items{
    private String name;
    private double price;
    private int quantity;

    //Constructor

    Items(String name , double price , int quantity){
        this.name = name ;
        this.price = price ;
        this.quantity = quantity;
    }

    //Methods

    double getTotalPrice(){
        double totalPrice = this.price * quantity;
        return totalPrice;
    }

    void displayItemsDetails(){
         System.out.println("Name: " + this.name + "\nPrice : " + this.price + "\nQuantity: " + this.quantity + "\nTotal price: " + getTotalPrice());
    }

    void updateQuantity(int newQuantity){
        this.quantity = newQuantity;
    }

}
public class OnlineShopingCart {
    public static void main(String[] args){
        Items product1 = new Items("iphone 11", 50000, 2);
        product1.updateQuantity(5);
        product1.displayItemsDetails();

    }
}
