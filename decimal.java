import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}



public class decimal {
    Node head;
    Scanner sc = new Scanner(System.in);

    void create(int value) {

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
            }
            else {
                newNode.next = head ;
                head = newNode;
            }
        
    }
    void convert(int num) {

    while (num != 0) {

        int remainder = num % 2;

        create(remainder);

        num = num / 2;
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

    public static void main(String[] args) {

        decimal list = new decimal();

        list.convert(4);

        
        list.display();

    }




}
