package FrameCollections.LinkList;


public class ImplementationOfLinkList {
    public static class Node{
        private String data;
        private Node next;

        //Constructor
        Node(String data){
            this.data = data;
        }

        //Setter
        public void setData(String data){this.data = data;};
        public void setNext(Node next){this.next = next;};

        //Getter

        public String getData(){return this.data;};
        public Node getNext(){return this.next;};
    }
    public static class linkList{
        private Node head;
        private Node tail;

        //Add Element at last
        public void addElement(String val){
            Node node = new Node(val);
            if(head == null){
                head = node;
            }else{
                tail.next = node;
            }
            tail = node;
        }

        //Add Element At beginning

        public void addElementAtEnd(String val){
            Node node = new Node(val);
            if(head == null){
                head = node;
            }else{
                node.next = head;
            }
            head = node;
        }

        //Insert at index

        public void insertAt(int index , String data){
            int count = 0 ;
            Node newNode = new Node(data);
            Node temp = head;
            if(index == 0 ){
                newNode.next = head;
                head = newNode;
                return;
            }
            while(temp != null){
                count++;
                if(count-1 == index-1){
                    newNode.next = temp.next;
                    temp.next = newNode;
                }
                temp = temp.next;
            }
        }
        //Display
        public void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }

        //Size
        public int size(){
            Node temp = head;
            int count = 0;
            while(temp != null){
                count++;
                temp = temp.next;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        linkList list = new linkList();
        list.addElement("Hasnain");
        list.addElementAtEnd("is");
        list.addElementAtEnd("This");
        list.insertAt(3,"Hello");
        System.out.println(list.size());
        list.display();
    }
}
