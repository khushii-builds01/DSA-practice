package Collection;

import java.util.PriorityQueue;
import java.util.Queue;

public class priorityQueueBasics {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>((a,b) -> b - a);
        // maxHeap condition ->high value->high priority
        //Default behaviour-> Integers->less Value-> high priority
        pq.offer(10);
        pq.offer(20);
        pq.offer(30);
        pq.offer(40);
        System.out.println(pq);

        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
    }
}
