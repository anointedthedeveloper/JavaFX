package Session5;
class LoopThreads implements Runnable {
    @Override
    public void run () {
        System.out.println("Printing The I thread");
        for (int i = 0; i < 10; i++) {
            System.out.println("Printing Thread" + " " + i);
            try {
                //Sleep thread for 1 milisecond
                Thread.sleep(1000);
                System.out.println("Thread " + i + " slept for 1 ms");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Thread was interrupted");
            }
        }
    }

    public static void main(String[] args) {
        LoopThreads t1 = new LoopThreads();
        Thread aThread = new Thread(t1);
        aThread.start();
    }
}