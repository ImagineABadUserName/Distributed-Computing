import java.util.LinkedList;

class SharedBuffer {
    private LinkedList<Integer> list = new LinkedList<>();
    private final int CAPACITY = 2;

    public synchronized void produce(int value) throws InterruptedException {
        while (list.size() == CAPACITY) {
            System.out.println("Buffer full. Producer waiting...");
            wait();
        }
        list.add(value);
        System.out.println("Produced: " + value);
        notify(); // Wake up consumer
    }

    public synchronized int consume() throws InterruptedException {
        while (list.isEmpty()) {
            System.out.println("Buffer empty. Consumer waiting...");
            wait();
        }
        int value = list.removeFirst();
        System.out.println("Consumed: " + value);
        notify(); // Wake up producer
        return value;
    }
}

public class ProducerConsumerLocal {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        // Producer Thread
        new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) { e.printStackTrace(); }
        }).start();

        // Consumer Thread
        new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(2000);
                }
            } catch (InterruptedException e) { e.printStackTrace(); }
        }).start();
    }
}