package MuiltiThread.Synchronization_And_Locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Lock_Fairness_UnFairness {

    private Lock lock = new ReentrantLock();
    public void AcessReources(){
        System.out.println(Thread.currentThread().getName()+"Acuqiured The Lock");
        Thread.sleep();
    }



}
