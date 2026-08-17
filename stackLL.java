import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LL {

    Node top = null;

    // Push
    void push(int data) {

        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;
    }

    // Pop
    void pop() {

        if (top == null) {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println("Deleted: " + top.data);

        top = top.next;
    }

    // Peek
    void peek() {

        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Top element: " + top.data);
    }

    // Display
    void display() {

        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}
public class stackLL{
    public static void main(String[] args) {

        LL stack = new LL();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack:");
        stack.display();

        stack.peek();

        stack.pop();

        System.out.println("After pop:");
        stack.display();
    }
}