import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

    public static void showQueue() {

        Queue<String> q = new LinkedList<>();

        q.add("Food Expense");
        q.add("Travel Expense");
        q.add("Shopping Expense");

        System.out.println("Queue (FIFO Order):");

        while (!q.isEmpty()) {

            System.out.println(q.poll());

        }
    }
}
