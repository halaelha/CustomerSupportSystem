
public class PerformanceTest {

    public static void main(String[] args) {

        int[] sizes = {10, 50, 100};
        int repetitions = 1000;

        System.out.println("===== SUPPORTDESK PERFORMANCE TEST =====");
        System.out.println("Average execution time in nanoseconds");

        for (int n : sizes) {

            long linkedTime = 0;
            long searchTime = 0;
            long queueTime = 0;
            long priorityTime = 0;
            long stackTime = 0;

            for (int r = 0; r < repetitions; r++) {

                Node head = null;
                Queue q = new Queue();
                PriorityQueue pq = new PriorityQueue();
                Stack stack = new Stack();

                Node[] data = new Node[n];

                for (int i = 0; i < n; i++) {
                    data[i] = new Node(
                            i + 101,
                            "Customer " + i,
                            "Sample issue",
                            3 - (i % 3));
                }

                // Linked List insertion
                long start = System.nanoTime();

                for (int i = 0; i < n; i++) {
                    head = Main.insertAtFront(head, data[i]);
                }

                linkedTime += System.nanoTime() - start;

                // Linked List worst-case search
                start = System.nanoTime();

                Node result = Main.searchTicket(head, 101);

                searchTime += System.nanoTime() - start;

                if (result == null) {
                    throw new IllegalStateException("Search failed");
                }

                // Circular Queue insertion
                start = System.nanoTime();

                for (int i = 0; i < n; i++) {
                    q.enqueue(data[i]);
                }

                queueTime += System.nanoTime() - start;

                // Priority Queue insertion
                start = System.nanoTime();

                for (int i = 0; i < n; i++) {
                    pq.enqueuePriority(data[i]);
                }

                priorityTime += System.nanoTime() - start;

                // Stack push
                start = System.nanoTime();

                for (int i = 0; i < n; i++) {
                    stack.push(data[i]);
                }

                stackTime += System.nanoTime() - start;
            }

            System.out.println("\nNumber of tickets: " + n);
            System.out.println("--------------------------------");

            System.out.println("Linked List insertion: "
                    + linkedTime / repetitions + " ns");

            System.out.println("Linked List search: "
                    + searchTime / repetitions + " ns");

            System.out.println("Circular Queue insertion: "
                    + queueTime / repetitions + " ns");

            System.out.println("Priority Queue insertion: "
                    + priorityTime / repetitions + " ns");

            System.out.println("Stack push: "
                    + stackTime / repetitions + " ns");
        }
    }
}
