package Queue;

import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Demo2 {
    static void main() {
        Queue<Integer> q1=new ArrayBlockingQueue<>(4) ;
        q1.add(30);
        q1.add(15);
        q1.add(20);
        q1.add(10);
        try{
            q1.add(4);
        } catch (Exception e) {
            System.out.println(e);

        }
        //q1.add(2);
        System.out.println(q1);




    }
}
