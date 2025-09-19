public class task1 {
    private final int start;
    private final int end;
    private boolean oddTurn = true; // Start with odd thread

    public task1(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public synchronized void printOdd() {
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                while (!oddTurn) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("Odd Thread: " + i);
                oddTurn = false;
                notifyAll();
            }
        }
    }

    public synchronized void printEven() {
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                while (oddTurn) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("Even Thread: " + i);
                oddTurn = true;
                notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        int start = 1;  // starting number
        int end = 20;   // ending number

        task1 printer = new task1(start, end);

        Thread oddThread = new Thread(printer::printOdd);
        Thread evenThread = new Thread(printer::printEven);

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Printing complete.");
    }
}
