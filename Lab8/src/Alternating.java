public class Alternating {
    static class NumberPrinter {
        private int current = 0;
        private final int max;
        private boolean evenTurn = true;

        public NumberPrinter(int max) {
            this.max = max;
        }

        public synchronized void printEven() {
            while (current <= max) {
                while (!evenTurn && current <= max) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                if (current > max) break;
                if (current % 2 == 0) {
                    System.out.println("Even: " + current);
                    current++;
                    evenTurn = false;
                    notifyAll();
                }
            }
        }

        public synchronized void printOdd() {
            while (current <= max) {
                while (evenTurn && current <= max) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                if (current > max) break;
                if (current % 2 == 1) {
                    System.out.println("Odd: " + current);
                    current++;
                    evenTurn = true;
                    notifyAll();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        NumberPrinter printer = new NumberPrinter(20);

        Thread evenThread = new Thread(printer::printEven);
        Thread oddThread = new Thread(printer::printOdd);

        evenThread.start();
        oddThread.start();

        evenThread.join();
        oddThread.join();

        System.out.println("Done.");
    }
}

