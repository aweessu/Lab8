public class Task4Downloader {

    static class DownloadPart implements Runnable {
        private final String partName;
        private final int startPercent;
        private final int endPercent;

        public DownloadPart(String partName, int startPercent, int endPercent) {
            this.partName = partName;
            this.startPercent = startPercent;
            this.endPercent = endPercent;
        }

        @Override
        public void run() {

            for (int p = startPercent + 10; p <= endPercent; p += 10) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    return;
                }
                System.out.println(partName + " downloaded " + p + "%");
            }
            System.out.println(partName + " finished.");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new DownloadPart("Part 1", 0, 33));
        Thread t2 = new Thread(new DownloadPart("Part 2", 33, 66));
        Thread t3 = new Thread(new DownloadPart("Part 3", 66, 100));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Download complete!");
    }
}
