public class ParallelSum {

    static class PartSum implements Runnable {
        private final int[] arr;
        private final int start;
        private final int end;
        private long result;

        public PartSum(int[] arr, int start, int end) {
            this.arr = arr;
            this.start = start;
            this.end = end;
        }

        @Override
        public void run() {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += arr[i];
            }
            result = sum;
        }

        public long getResult() {
            return result;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int size = 1_000_000;
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = 1;
        }

        int mid = size / 2;

        PartSum part1 = new PartSum(arr, 0, mid);
        PartSum part2 = new PartSum(arr, mid, size);

        Thread t1 = new Thread(part1);
        Thread t2 = new Thread(part2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        long total = part1.getResult() + part2.getResult();
        System.out.println("Final sum = " + total);
    }
}
