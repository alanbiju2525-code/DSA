import java.util.Scanner;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}



public class circularll {
    Scanner sc = new Scanner(System.in);

    Node head;
    void create(){
        Node temp = null;
        System.out.println("Eneter thr no of nodes : ");
        int n = sc.nextInt();


       
        for(int i=0; i<n; i++){

            System.out.print("Enter the value : ");
            int value = sc.nextInt();
            Node newNode = new Node(value);
            if(head == null){
                head = newNode;
                temp = newNode;
            }
            else{
                temp.next = newNode;
                temp = newNode;
            }
        }
        temp.next = head;
    }
    void display(){
        Node temp;
        temp = head;
        do{
            System.out.print(temp.data+" >> ");
            temp = temp.next;
        }while(temp != head);
        System.out.print("HEAD");
    }
    void delete(){
        Node temp;
        temp = head;
        System.out.print("\nEnter the position of the node to be deleted : ");
        int x = sc.nextInt();
        if(x==1){
            
           
            while (temp.next!=head){
                
                temp=temp.next;
            }
            temp.next=head.next;
            head=head.next;      
            return;
            
        }
        else{
            for(int i=0;i<x-2;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }
    }
    void insert(){
        Node temp;
        temp = head;
        System.out.print("\nEnter the position of the node to be Entered: ");
        int x = sc.nextInt();
        System.out.print("Enter the value : ");
        int value = sc.nextInt();

        Node newNode = new Node(value);

        if(x==1){
           
            
            while (temp.next!=head){
                
                temp=temp.next;
            }
            newNode.next = head;
            temp.next=newNode;
            head = newNode;
            return;
        }
        else{
           
                for(int i =0; i<x-2; i++){
                    temp = temp.next;
                }
                newNode.next=temp.next;
                temp.next=newNode;
                
                temp = newNode;

            
        }
    }
    
    public static void main(String[] args){
        circularll list = new circularll();
        list.create();
        // list.display();
        // list.delete();
        list.display();
        list.insert();
   
        list.display();
    }
}
