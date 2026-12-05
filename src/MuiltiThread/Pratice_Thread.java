package MuiltiThread;

import java.lang.Runnable;

class secand extends Thread{
    @Override
    public void run() {
        System.out.println("T1 Using  Thread Class ");
    }
}
class third implements Runnable{

    @Override
    public void run() {
        System.out.println(" i and T2 using runable Interface");
    }
}

public class Pratice_Thread {
    static void main ( String [] args){
        System.out.println("Hello  i am main Thread ");
        secand obj = new secand();
        obj.start();
        third T3 = new third();
        Thread t = new Thread(T3);
        t.start();

    }
}
