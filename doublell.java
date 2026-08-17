import java.util.Scanner;

class Node{
    int data;
    Node prev;
    Node next;
    
    Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}


public class doublell {
    Scanner sc = new Scanner(System.in);
    Node head;

    void create(){
        System.out.println("Enter the no of nodes to be created : ");
        int n = sc.nextInt();
        Node temp = null;

        for(int i = 0; i<n; i++){
            System.out.println("Enter the value : ");
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if(head == null){
                head = newNode;
                temp = newNode;
            }
            else{
                temp.next = newNode;
                newNode.prev = temp;
                temp = newNode;
            }
        }
    }


    void insert(){
        System.out.print("Enter the position to be insert : ");
        int x = sc.nextInt();
        System.out.print("Enter the Value : ");
        int value = sc.nextInt();

        Node temp;
        temp = head;
        Node newNode = new Node(value);

        if(x==1){
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        else{
            for(int i=0; i<x-2; i++){
                temp = temp.next;
            }
            Node nextNode = null;
            nextNode = temp.next;

            temp.next = newNode;
            newNode.prev = temp;

            newNode.next = nextNode;
            if(nextNode != null){
    nextNode.prev = newNode;
}
        }
    }


    void delete(){
        System.out.print("Enter the node to be delete : ");
        int x = sc.nextInt();
        Node temp = head;
        if(x==1){
            head = temp.next;
            temp.next.prev = null;
        }
        else{
            for(int i =0; i<x-1; i++){
                temp = temp.next;
                
            }
            temp.prev.next = temp.next;

            if(temp.next!=null){
                temp.next.prev = temp.prev;
            }
        }
    }
    void update(){
        System.out.print("Enter the position of the node to be updated : ");
        int x = sc.nextInt();
        System.out.print("Ente the value : ");
        int value = sc.nextInt();

        Node temp = head;
        for(int i = 0;i<x-1; i++){
            temp = temp.next;
        }
        if(temp!=null){
            temp.data = value;
        }
    }



        void display(){
    Node temp = head;
    Node last = null;

    // Forward
    while(temp != null){
        System.out.print(temp.data + " >> ");
        last = temp;
        temp = temp.next;
    }

    System.out.print("NULL\n");

    // Backward
    temp = last;

    while(temp != null){
        System.out.print(temp.data + " >> ");
        temp = temp.prev;
    }

    System.out.print("NULL");
}
    



    public static void main(String[] args){
        doublell list = new doublell();

        list.create();
        //list.insert();
        //list.delete();
        list.update();
        list.display();

    }
}
