import java.util.Scanner;

class Stack1 {

    int[] stack;
    int top = -1;

    Stack1(int size) {
        stack = new int[size];
    }

    // Push
    void push(int data) {

        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        top++;
        stack[top] = data;
    }

    // Pop
    void pop() {

        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println("Deleted: " + stack[top]);
        top--;
    }

    // Peek
    void peek() {

        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Top element: " + stack[top]);
    }

    // Display
    void display() {

        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Stack:");

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}
public class stack{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        Stack1 s = new Stack1(size);

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        s.peek();

        s.pop();

        s.display();
    }
}
