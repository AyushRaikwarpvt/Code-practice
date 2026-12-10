
package MuiltiThread.Synchronization_And_Locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


// ACCOUNT HOLDER CLASS
class Account_Holders {

    private final int account_Number;
    private final String account_Name;
    private int balance;

    // Each account has its own lock
    private final Lock lock = new ReentrantLock();

    public Account_Holders(int account_Number,
                           String account_Name,
                           int balance) {

        this.account_Number = account_Number;
        this.account_Name = account_Name;
        this.balance = balance;
    }

    // Package-private methods: used by ATM while holding lock

    Lock getLock() {
        return lock;
    }

    int getBalance() {
        return balance;
    }

    void setBalance(int balance) {
        this.balance = balance;
    }

    // Safe balance checking
    public int checkBalance() {

        lock.lock();

        try {
            return balance;
        }
        finally {
            lock.unlock();
        }
    }

    public String getAccountName() {
        return account_Name;
    }
}


// ATM CLASS
class Atm {

    private final Account_Holders account;

    public Atm(Account_Holders account) {
        this.account = account;
    }

r
    // WITHDRAW METHOD
    void Withdraw(int amount) {

        Lock lock = account.getLock();

        System.out.println(
                Thread.currentThread().getName()
                        + " Processing Withdraw..."
        );

        try {

            // Wait maximum 3 seconds
            if (lock.tryLock(3, TimeUnit.SECONDS)) {

                try {

                    if (amount > 0 && amount <= account.getBalance()) {

                        Thread.sleep(1000);

                        int newBalance =
                                account.getBalance() - amount;

                        account.setBalance(newBalance);

                        System.out.println(
                                Thread.currentThread().getName()
                                        + " Withdrawn: " + amount
                                        + " | Remaining Balance: "
                                        + account.getBalance()
                        );

                    }
                    else {
                        System.out.println("Withdraw Failed: Insufficient balance or invalid amount");
                    }

                }
                finally {

                    // Release lock
                    lock.unlock();

                    System.out.println("Withdraw Lock Released");
                }

            }
            else {

                System.out.println(
                        "Withdraw Failed: Lock not available within 3 seconds"
                );
            }

        }
        catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Withdraw Interrupted");
        }
    }


    // DEPOSIT METHOD
    void Deposite(int amount) {

        Lock lock = account.getLock();

        System.out.println(
                Thread.currentThread().getName()
                        + " Processing Deposit..."
        );

        // Without argument tryLock()
        if (lock.tryLock()) {

            try {

                if (amount > 0) {

                    Thread.sleep(1000);

                    int newBalance =
                            account.getBalance() + amount;

                    account.setBalance(newBalance);

                    System.out.println(
                            Thread.currentThread().getName()
                                    + " Deposited: " + amount
                                    + " | Total Balance: "
                                    + account.getBalance()
                    );

                }
                else {

                    System.out.println("Invalid Deposit Amount");
                }

            }
            catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println("Deposit Interrupted");
            }
            finally {

                // Release lock
                lock.unlock();

                System.out.println("Deposit Lock Released");
            }

        }
        else {

            // No waiting
            System.out.println(
                    "Deposit Failed: Account is currently busy"
            );
        }
    }
}


// MAIN CLASS
public class Locks_Ex2 {

    public static void main(String[] args) {

        // Two independent accounts

        Account_Holders SBI =
                new Account_Holders(4361, "Ayush Raikwar", 200);

        Account_Holders HDFC =
                new Account_Holders(3423, "Divyanshu Verma", 300);


        // ATM objects associated with accounts

        Atm sbiAtm = new Atm(SBI);

        Atm hdfcAtm = new Atm(HDFC);


        // Two threads accessing SAME SBI account

        Thread t1 = new Thread(() -> {
            sbiAtm.Withdraw(100);
        }, "Withdraw-Thread");


        Thread t2 = new Thread(() -> {
            sbiAtm.Deposite(300);
        }, "Deposit-Thread");


        // Start first thread
        t1.start();

        try {

            // Give first thread time to acquire lock
            Thread.sleep(200);

        }
        catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        // Start second thread
        t2.start();


        // Independent HDFC account
        Thread t3 = new Thread(() -> {
            hdfcAtm.Withdraw(100);
        }, "HDFC-Thread");

        t3.start();


        // Final balance after transactions
        try {

            t1.join();
            t2.join();
            t3.join();

        }
        catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        System.out.println("\n------ FINAL BALANCE ------");

        System.out.println(
                "SBI Balance: " + SBI.checkBalance()
        );

        System.out.println(
                "HDFC Balance: " + HDFC.checkBalance()
        );
    }
}
