public class Main {
    public static void main(String[] args) {
        
        // 1: Using Anonymous Class
        // create a new Runnable implementation
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from Anonymous Class Thread!");
            }
        });

        // 2: Using a Lambda Expression
        Thread t2 = new Thread(() -> {
            System.out.println("Hello from Lambda Thread!");
        });

        // Start both threads
        t1.start();
        t2.start();
    }
}