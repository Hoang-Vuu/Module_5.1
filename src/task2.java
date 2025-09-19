import java.util.Random;

public class task2 {
    // Worker thread to calculate partial sum
    static class SumTask implements Runnable {
        private final int[] array;
        private final int start;
        private final int end;
        private long partialSum = 0;

        public SumTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        public void run() {
            for (int i = start; i < end; i++) {
                partialSum += array[i];
            }
        }

        public long getPartialSum() {
            return partialSum;
        }
    }

    public static void main(String[] args) {
        // Step 1: Generate array with random integers
        int size = 100_000;
        int[] numbers = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            numbers[i] = rand.nextInt(100); // random integers between 0-99
        }

        // Step 2: Determine number of available processors
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Available processor cores: " + cores);

        // Step 3: Divide array into portions
        int chunkSize = size / cores;
        SumTask[] tasks = new SumTask[cores];
        Thread[] threads = new Thread[cores];

        // Step 4: Create and start threads
        for (int i = 0; i < cores; i++) {
            int start = i * chunkSize;
            int end = (i == cores - 1) ? size : start + chunkSize; // last thread handles remaining elements
            tasks[i] = new SumTask(numbers, start, end);
            threads[i] = new Thread(tasks[i]);
            threads[i].start();
        }

        // Step 5: Wait for threads to finish
        long totalSum = 0;
        for (int i = 0; i < cores; i++) {
            try {
                threads[i].join();
                totalSum += tasks[i].getPartialSum();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Step 6: Output total sum
        System.out.println("Total sum of array elements: " + totalSum);

        long singleThreadSum = 0;
        for (int n : numbers) {
            singleThreadSum += n;
        }
        System.out.println("Verification (single-thread sum): " + singleThreadSum);
    }
}
