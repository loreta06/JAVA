import java.util.concurrent.atomic.AtomicInteger;

public class PrimeThreads {
    private static final AtomicInteger total = new AtomicInteger();

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws InterruptedException {
        int max = 100000;
        int threadCount = 4;
        int size = max / threadCount;
        Thread[] threads = new Thread[threadCount];

        for (int t = 0; t < threadCount; t++) {
            int start = t * size + 1;
            int end = (t + 1) * size;

            threads[t] = new Thread(() -> {
                int count = 0;
                for (int n = start; n <= end; n++) {
                    if (isPrime(n)) {
                        count++;
                    }
                }
                total.addAndGet(count);
                System.out.println(start + "-" + end + ": " + count);
            });
            threads[t].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("სულ: " + total.get());
    }
}
