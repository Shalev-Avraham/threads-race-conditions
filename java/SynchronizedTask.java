class Foo {
    public int bar = 0;

    // Use the synchronized keyword to ensure only one thread 
    // enters this method at a time (Locking 'this' object)
    public synchronized void baz() {
        bar++;
    }
}

public class SynchronizedTask {
    public static void main(String[] args) throws InterruptedException {
        Foo f = new Foo();
        Thread[] threads = new Thread[100];

        for (int i = 0; i < 100; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100000; j++) {
                    f.baz();
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        // Result MUST be exactly 10,000,000 now.
        System.out.println("Fixed value of bar: " + f.bar);
    }
}