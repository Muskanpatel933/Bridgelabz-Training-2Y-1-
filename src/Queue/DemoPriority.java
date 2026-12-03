package Queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class DemoPriority {
    static void main(String[] args) {
        PriorityQueue<Integer> q1 = new PriorityQueue<>();
        q1.add(30);
        q1.add(40);
        q1.add(3);
        q1.add(2);
        q1.add(4);

        System.out.println(q1);

    }
}
