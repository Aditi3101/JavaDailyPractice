package RandomConcepts;

public class Volatile {

    volatile boolean running = true;

    public static void main(String[] args) {

        Volatile data = new Volatile();

        Thread t1 = new Thread(() -> {

            while (data.running) {
                // Thread 1 keeps running
            }

            System.out.println("Thread stopped");
        });

        Thread t2 = new Thread(() -> {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            data.running = false;

            System.out.println("Running changed to false");
        });

        t1.start();
        t2.start();
    }
}