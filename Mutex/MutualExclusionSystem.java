import java.util.*;
import java.util.concurrent.PriorityBlockingQueue;

public class MutualExclusionSystem {

    // A class to represent a request in the system
    static class Request implements Comparable<Request> {
        int threadId;
        int[] timestamp;

        Request(int threadId, int[] timestamp) {
            this.threadId = threadId;
            this.timestamp = timestamp;
        }

        @Override
        public int compareTo(Request other) {
            return VectorClock.compare(this.timestamp, this.threadId, other.timestamp, other.threadId);
        }
    }

    // Coordination Mechanism: A Priority Queue based on Vector Clock timestamps
    private final PriorityBlockingQueue<Request> requestQueue = new PriorityBlockingQueue<>();
    private boolean resourceInUse = false;
    private final int numThreads = 3;

    // The Shared Resource (Critical Section)
    public synchronized void accessResource(int threadId, int[] timestamp) throws InterruptedException {
        Request myRequest = new Request(threadId, timestamp);
        requestQueue.add(myRequest);
        
        System.out.println("[LOG] Thread " + threadId + " REQUESTING access with VC: " + Arrays.toString(timestamp));

        // Wait until this thread's request is at the top of the queue and resource is free
        while (resourceInUse || requestQueue.peek() != myRequest) {
            wait();
        }

        // ENTERING Critical Section
        resourceInUse = true;
        System.out.println(" >>> [LOG] Thread " + threadId + " ENTERING Critical Section.");
        
        Thread.sleep(2000); // Simulate work

        // RELEASING Shared Resource
        System.out.println(" <<< [LOG] Thread " + threadId + " RELEASING Resource.");
        requestQueue.poll(); // Remove self from queue
        resourceInUse = false;
        notifyAll(); // Wake up other waiting threads
    }

    public static void main(String[] args) {
        MutualExclusionSystem system = new MutualExclusionSystem();

        for (int i = 0; i < 3; i++) {
            final int threadId = i;
            new Thread(() -> {
                VectorClock vc = new VectorClock(3, threadId);
                try {
                    // Each thread makes two requests over time
                    for (int j = 0; j < 2; j++) {
                        Thread.sleep((long) (Math.random() * 1000)); // Random delay before request
                        vc.tick(); // Event: Generating a request
                        system.accessResource(threadId, vc.getClock());
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}