import java.util.Scanner;

class queue {
    int queue[];
    int front = -1;
    int rear = -1;

    queue(int size){
        queue = new int[size];
    }

    void enqueue(int value){
        if(rear == queue.length - 1){
            System.out.println("Queue is full");
            return;
        }
        if(front == -1){
            front = 0;
        }
        rear ++;
        queue[rear] = value;
    }
    void dequeue(){
        if(front == -1){
            System.out.println("Queue is empty");
            return ;
        }
        System.out.println(queue[front] + " is delted");
        if(front == rear){
            front = -1;
            rear = -1;
        }
        else{
            front++;
        }
    }
    void peek(){
        if(front == -1){
            System.out.println("Queue is empty");
            return ;
        }
        System.out.println(queue[front] + " is the first element in the queue");
    }
    void display(){
        if(front == -1){
            System.out.println("Queue is empty");
            return ;
        }
        System.out.print("Queue : ");
        for(int i = front; i<=rear; i ++){
            System.out.print(queue[front] + " ");
            front++;
        }
    }

}
public class singleQ{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the queue :  ");
        int s = sc.nextInt();

        queue q = new queue(s);
        q.enqueue(1);
        q.enqueue(12);
        q.enqueue(2);
        q.enqueue(8);
        q.enqueue(9);
        q.enqueue(9);
        q.dequeue();
        q.peek();
        q.display();

        sc.close();

    }
}
