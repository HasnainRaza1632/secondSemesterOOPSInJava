package FrameCollections.LinkList;
class Node{
    private int data;
    private Node nextAddress;

//    constrtuctor

    Node(int data){
        this.data = data;
    }

    //Set Node
    public void setNextAddress(Node nextAddress){
        this.nextAddress = nextAddress;
    }
    //Get data
    public int getData(){return this.data;};
    public Node getAddress(){return this.nextAddress;};

}
public class LlFromScrate {
    public static void Display(Node head){
        if(head == null){return;}
        System.out.println(head.getData());
        Display(head.getAddress());
    }

    public static int LengthOfLL(Node head , int count){
        if (head == null) {
            return count;
        }
        count++;
        return LengthOfLL(head.getAddress(),count);
    }

    public static int getLengthOfLLwithoutReccussion(Node head){
       int count = 0 ;
       while(head != null){
           count++;
           head = head.getAddress();
       }

       return count;
    }
    public static void main(String[] args) {
        Node list = new Node(10);
        Node list1 = new Node(12);
        list.setNextAddress(list1);
        Display(list);
        System.out.println(LengthOfLL(list,0));
        System.out.println(getLengthOfLLwithoutReccussion(list));
    }
}
