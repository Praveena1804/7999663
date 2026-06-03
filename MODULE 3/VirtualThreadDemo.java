class VirtualThreadDemo {
    public static void main(String[] args) throws Exception {
        Thread[] threads = new Thread[10];

        for(int i = 0; i < 10; i++) {
            threads[i] = Thread.startVirtualThread(() -> {
                System.out.println("Running");
            });
        }

        for(Thread t : threads) {
            t.join(); // wait for each thread
        }
    }
}