package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class StackWithQueue {

    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    public void push(int data)
    {
        q1.offer(data);
        while (!q1.isEmpty())
        {
            q2.offer(q1.poll());
        }
        while (!q2.isEmpty())
        {
            q1.offer(q2.poll());
        }
    }


    public int peek()
    {
        if(q1.isEmpty())
        {
            System.out.println("Queue is Empty ");
            return -1;
        }
        return q1.peek();
    }


    public int pop()
    {
        if(q1.isEmpty())
        {
            System.out.println("Queue is Empty ");
        }


        return q1.poll();
    }


    public void display()
    {
        System.out.println(q1);
    }


    public int size()
    {
        return q1.size();
    }


    public boolean isEmpty()
    {
        if(q1.isEmpty())
        {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {


        StackWithQueue q1=new StackWithQueue();
        q1.push(10);
        q1.push(20);
        q1.push(30);
        q1.push(40);


        q1.display();


        System.out.println(q1.peek());


        q1.pop();


        q1.display();


        System.out.println(q1.size());


        System.out.println(q1.isEmpty());



}

    }
