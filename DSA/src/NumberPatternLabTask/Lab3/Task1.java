package NumberPatternLabTask.Lab3;

class Item{
    String name;
    int quantity;
    double price;

    Item(String n , double p , int q){
        quantity = q;
        name = n;
        price = p;
    }

    double getTotalprice(){
        return quantity*price;
    }

    void displayItemDetails(){
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + getTotalprice());
    }

    void updateQuantity(int newQuantity){
        quantity += newQuantity;
    }
}

public class Task1 {
    public  static void main(String[] args) {
      Item t1 = new Item("Pizza" , 500 , 5);
      t1.displayItemDetails();
    }
}
