package MuiltiThread.Synchronization_And_Locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
    private final Lock lock  = new ReentrantLock();

    public void OuterMethod()
    {
        lock.lock();
        try{
            System.out.println("OuterMethod are calling ");
            innermethod();
        }finally {
            lock.unlock();
        }
    }

    public void innermethod(){
        lock.lock();
        try{
            System.out.println("innermethod are calling ");
        }finally {
            lock.unlock();
        }
    }

    public static void main(String[] args)
    {
        ReentrantExample example = new ReentrantExample();
        example.OuterMethod();
    }
}
