import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class count {

    Scanner sc = new Scanner(System.in);

    Node head;

    void create() {

        Node temp = head;

        System.out.print("Enter the total no of nodes : ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter the data of node : ");
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                temp = newNode;
            }
            else {
                temp.next = newNode;
                temp = newNode;
            }
        }
    }

    int countnodes(){
        Node temp;
        temp = head;
        int count=0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    

    
    public static void main(String[] args) {

        count list = new count();

        list.create();
        int n = list.countnodes();
        System.out.println("Totatl node : "+n);
        
}
}
