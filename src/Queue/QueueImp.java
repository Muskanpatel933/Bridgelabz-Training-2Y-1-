package Queue;

import java.util.Queue;

public class QueueImp {
    int arr[] = new int[5];
    int size;
    int front;
    int rear;

    public void enQueue(int data) {
        if (arr.length == rear) {
            System.out.println("Queue is full");
            return;
        }
        arr[rear] = data;
        rear++;
        size++;
    }

    public void display() {
        for (int i = front; i < rear; i++) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    public void deQueue(){
        if(size==0){
            System.out.println("Queue is Empty");
            return;
        }
        int data = arr[front];
        front++;
        size--;
        System.out.println(data+"Element removed");

    }

    public static void main(String[] args) {
        QueueImp q1 = new QueueImp();
        q1.enQueue(10);
        q1.enQueue(20);
        q1.enQueue(30);
        q1.enQueue(40);
        q1.enQueue(50);
        q1.enQueue(60);

        q1.display();
        q1.deQueue();
        q1.deQueue();
        q1.deQueue();
        q1.deQueue();
        q1.deQueue();




    }
}
