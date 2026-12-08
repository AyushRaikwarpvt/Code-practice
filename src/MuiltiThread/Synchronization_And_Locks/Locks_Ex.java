package MuiltiThread.Synchronization_And_Locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class BankAccount {

    private int balance = 100000;
    private final Lock lock = new ReentrantLock();
    void withdraw(int amount) {
        System.out.println(
                Thread.currentThread().getName()
                        + " Trying to Withdraw"
        );

        try {
            if (lock.tryLock(3, TimeUnit.SECONDS)) {
                try {
                    if (amount <= balance) {
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " Withdrawal Processing"
                        );
                        Thread.sleep(1000);
                        balance -= amount;
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " Withdrawal Complete. Remaining Balance: "
                                        + balance
                        );
                    } else {
                        System.out.println(
                                "Insufficient Balance"
                        );
                    }
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println(
                        Thread.currentThread().getName()
                                + " Could not acquire lock"
                );
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Locks_Ex {

    public static void main(String[] args) {

        BankAccount sbi = new BankAccount();

        Runnable task = new Runnable() {

            @Override
            public void run() {
                sbi.withdraw(50);
            }
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();
    }
}
