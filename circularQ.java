import java.util.Scanner;

class CircularQueue {

    int[] queue;
    int front = -1;
    int rear = -1;

    // Constructor
    CircularQueue(int size) {
        queue = new int[size];
    }

    // Enqueue
    void enqueue(int value) {

        // Check if queue is full
        if ((rear + 1) % queue.length == front) {
            System.out.println("Queue is full");
            return;
        }

        // First element
        if (front == -1) {
            front = 0;
            rear = 0;
        } 
        else {
            rear = (rear + 1) % queue.length;
        }

        queue[rear] = value;

        System.out.println(value + " inserted");
    }

    // Dequeue
    void dequeue() {

        // Check if queue is empty
        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println(queue[front] + " deleted");

        // Only one element
        if (front == rear) {
            front = -1;
            rear = -1;
        } 
        else {
            front = (front + 1) % queue.length;
        }
    }

    // Peek
    void peek() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Front element: " + queue[front]);
    }

    // Display
    void display() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");

        

        while (front != rear) {

            System.out.print(queue[front] + " ");

            front = (front + 1) % queue.length;
        }
        System.out.print(queue[front] + " ");


        System.out.println();
    }
}

public class circularQ {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of circular queue: ");
        int size = sc.nextInt();

        CircularQueue q = new CircularQueue(size);

        int choice;

        do {

            System.out.println("\n----- CIRCULAR QUEUE MENU -----");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    int value = sc.nextInt();
                    q.enqueue(value);
                    break;

                case 2:
                    q.dequeue();
                    break;

                case 3:
                    q.peek();
                    break;

                case 4:
                    q.display();
                    break;

                case 5:
                    System.out.println("Program ended");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}