class Foo {
    public int bar = 0;
    public void baz() {
        bar++;
    }
}

public class CounterTask {
    public static void main(String[] args) throws InterruptedException {
        Foo f = new Foo();
        Thread[] threads = new Thread[100];

        for (int i = 0; i < 100; i++) {
            threads[i] = new Thread(() -> {
                // Increased from 1,000 to 100,000
                for (int j = 0; j < 100000; j++) { 
                    f.baz();
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        // Expected: 10,000,000 (100 threads * 100,000)
        // Result should be LESS than 10,000,000
        System.out.println("Final value of bar: " + f.bar);
    }
}