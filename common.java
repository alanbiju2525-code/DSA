import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class common {

    Node head1 = null;
    Node head2 = null;
    Node head3 = null;

    Scanner sc = new Scanner(System.in);

    // Create first linked list
    void create1() {

        Node temp1 = head1;

        System.out.print("Enter the total no of nodes for List 1: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter the data of node: ");
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head1 == null) {
                head1 = newNode;
                temp1 = newNode;
            }
            else {
                temp1.next = newNode;
                temp1 = newNode;
            }
        }
    }

    // Create second linked list
    void create2() {

        Node temp2 = head2;

        System.out.print("Enter the total no of nodes for List 2: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter the data of node: ");
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head2 == null) {
                head2 = newNode;
                temp2 = newNode;
            }
            else {
                temp2.next = newNode;
                temp2 = newNode;
            }
        }
    }

    // Add element to third linked list
    void create3(int value) {

        Node newNode = new Node(value);

        if (head3 == null) {
            head3 = newNode;
        }
        else {

            Node temp3 = head3;

            while (temp3.next != null) {
                temp3 = temp3.next;
            }

            temp3.next = newNode;
        }
    }

    // Display a linked list
    void display(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " >> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Find common elements
    void check() {

        Node temp1 = head1;

        while (temp1 != null) {

            Node temp2 = head2;

            while (temp2 != null) {

                if (temp1.data == temp2.data) {
                    create3(temp1.data);
                    break;
                }

                temp2 = temp2.next;
            }

            temp1 = temp1.next;
        }
    }

    public static void main(String[] args) {

        common list = new common();

        list.create1();
        list.create2();

        System.out.println("\nLinked List 1:");
        list.display(list.head1);

        System.out.println("\nLinked List 2:");
        list.display(list.head2);

        list.check();

        System.out.println("\nCommon Elements:");
        list.display(list.head3);
    }
}