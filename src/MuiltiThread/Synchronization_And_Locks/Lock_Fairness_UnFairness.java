package MuiltiThread.Synchronization_And_Locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Lock_Fairness_UnFairness {
    private Lock lock = new ReentrantLock(true);
    public void accessresources(){
        lock.lock();
        try{
            System.out.print(Thread.currentThread().getName()+"  Aquired The  Lock");
            System.out.println();
            Thread.sleep(1000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        finally {

            System.out.print(Thread.currentThread().getName()+"  Released The  Lock");
            System.out.println();
            lock.unlock();
        }
    }

    static void main(String[] args){
        Lock_Fairness_UnFairness Example = new Lock_Fairness_UnFairness();
        Runnable Task = new Runnable() {
            @Override
            public void run() {
                Example.accessresources();
            }
        };
        Thread t1 = new Thread(Task,"Thread1");
        Thread t2 = new Thread(Task, "Thread2");
        Thread t3 = new Thread(Task, "Thread3");
        try {
            t1.start();
            Thread.sleep(50);
            t2.start();
            Thread.sleep(50);
            t3.start();
            Thread.sleep(50);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }
}
