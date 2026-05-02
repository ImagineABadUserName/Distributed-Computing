import java.util.Arrays;

public class VectorClock {
    private int[] clock;
    private int id;

    public VectorClock(int numThreads, int id) {
        this.clock = new int[numThreads];
        this.id = id;
    }

    public synchronized void tick() {
        clock[id]++;
    }

    public synchronized int[] getClock() {
        return clock.clone();
    }

    // Compare two vector clocks for total ordering
    public static int compare(int[] c1, int id1, int[] c2, int id2) {
        boolean less = false;
        boolean greater = false;

        for (int i = 0; i < c1.length; i++) {
            if (c1[i] < c2[i]) less = true;
            if (c1[i] > c2[i]) greater = true;
        }

        if (less && !greater) return -1; // c1 is strictly less than c2
        if (greater && !less) return 1;  // c1 is strictly greater than c2
        
        // If concurrent or equal, use Thread ID as tie-breaker
        return Integer.compare(id1, id2);
    }
}