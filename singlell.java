import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class singlell {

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

    void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " >> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    void delete() {

        System.out.println("\nEnter the node to be delete : ");
        int x = sc.nextInt();

        Node temp = head;

        if (x == 1) {
            head = head.next;
        }
        else {
            for (int i = 0; i < x - 2; i++) {
                temp = temp.next;
            }

            temp.next = temp.next.next;
        }
    }

    void insert() {

        System.out.println("\nEnter the position to insert : ");
        int x = sc.nextInt();

        System.out.println("Enter the data : ");
        int value = sc.nextInt();

        Node newNode = new Node(value);

        if (x == 1) {
            newNode.next = head;
            head = newNode;
        }
        else {
            Node temp = head;

            for (int i = 0; i < x - 2; i++) {
                temp = temp.next;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }
    }

    void update() {

        System.out.println("\nEnter the position to update : ");
        int x = sc.nextInt();

        System.out.println("Enter the new data : ");
        int value = sc.nextInt();

        Node temp = head;

        for (int i = 1; i < x; i++) {
            temp = temp.next;
        }

        temp.data = value;
    }

    public static void main(String[] args) {

        singlell list = new singlell();

        list.create();

        System.out.println("\nOriginal Linked List:");
        list.display();

        // list.insert();
        // list.delete();
        // list.update();

        System.out.println("\nFinal Linked List:");
        list.display();
    }
}
