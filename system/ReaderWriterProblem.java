import java.util.concurrent.Semaphore;

public class ReaderWriterProblem {

    static int rc = 0;
    static Semaphore mutex = new Semaphore(1);
    static Semaphore db = new Semaphore(1);

    static class Reader extends Thread {
        int id;
        Reader(int id) { this.id = id; }

        public void run() {
            try {
                for (int i = 0; i < 3; i++) { // limited loops for demo
                    mutex.acquire();
                    rc++;
                    if (rc == 1)
                        db.acquire();
                    mutex.release();

                    System.out.println("Reader " + id + " is READING");
                    Thread.sleep(500);
                    System.out.println("Reader " + id + " finished READING");

                    mutex.acquire();
                    rc--;
                    if (rc == 0)
                        db.release();
                    mutex.release();

                    Thread.sleep(500);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static class Writer extends Thread {
        int id;
        Writer(int id) { this.id = id; }

        public void run() {
            try {
                for (int i = 0; i < 3; i++) { // limited loops for demo
                    db.acquire();
                    System.out.println("Writer " + id + " is WRITING");
                    Thread.sleep(700);
                    System.out.println("Writer " + id + " finished WRITING");
                    db.release();
                    Thread.sleep(700);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Reader r1 = new Reader(1);
        Reader r2 = new Reader(2);
        Writer w1 = new Writer(1);

        r1.start();
        r2.start();
        w1.start();
    }
}
