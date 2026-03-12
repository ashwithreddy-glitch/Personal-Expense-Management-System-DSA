import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void showPriorityQueue() {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(500);
        pq.add(100);
        pq.add(1000);

        System.out.println("Priority Queue:");

        while (!pq.isEmpty()) {

            System.out.println(pq.poll());

        }
    }
}