package MuiltiThread.Synchronization_And_Locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadwriteLock_Ex {
    private int count = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();

    public void increment() {
        writeLock.lock();
        try {
            count++;
        } finally {
            writeLock.unlock();
        }
    }

    public int getcount() {
        readLock.lock();
        try {
            return count;
        } finally {
            readLock.unlock();
        }
    }

    static void main(String[] args) throws InterruptedException {
        ReadwriteLock_Ex Counter = new ReadwriteLock_Ex();
        Runnable Readtask = new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName() + " Read " + Counter.getcount());
                }
            }
        };

        Runnable Writetask = new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    Counter.increment();
                    System.out.println(Thread.currentThread().getName() + " Incremented");
                }
            }
        };
        Thread WriterThread = new Thread(Writetask);
        Thread readerThread1 = new Thread(Readtask);
        Thread readerThread2 = new Thread(Readtask);

        WriterThread.start();
        readerThread1.start();
        readerThread2.start();

        WriterThread.join();
        readerThread1.join();
        readerThread2.join();

    }


}
