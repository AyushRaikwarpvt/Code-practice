package MuiltiThread.Methods_Practice;


import MuiltiThread.Syncronization;
import kotlin.jvm.Synchronized;

//first Thread
class A extends Thread{

    CiCd_Pipeline CiCd_Pipeline;
    A(CiCd_Pipeline Pipeline){
        this.CiCd_Pipeline = Pipeline;
    }
    public void run(){
        for (int i = 1; i <= 10000; i++) {
//            try {
//                Thread.sleep(4000);
////                Thread.interrupted(); Kuch bhi kam kr rh ho to Ruk joi
////                Thread.yield();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            CiCd_Pipeline.Increment();

        }
    }
}
//Secand Thread
class B extends Thread{
    B (String name){
        super(name);
    }
    CiCd_Pipeline CiCd_Pipeline;
    B(CiCd_Pipeline Pipeline){
        this.CiCd_Pipeline = Pipeline;
    }
    public void run(){
        for (int i = 1; i <=10000; i++) {
//            try{Thread.sleep(4000);
//            }catch (InterruptedException e){
//                throw new RuntimeException(e);
//            }
//            System.out.println("Varun Thread"+i);
            CiCd_Pipeline.Increment();
        }
    }
}

class CiCd_Pipeline  {
    CiCd_Pipeline(String name){
        super();
    }
    private int  count= 1;
    synchronized void Increment() {
        count++;
    }
    int Getcount(){
        return count;
    }
}
//MainThread
public class Methods_Ex {
    static void main(String[] args) throws InterruptedException {
        Methods_Ex obj = new Methods_Ex();
        CiCd_Pipeline Dynamic = new CiCd_Pipeline("Syncro_Ex");
        A a = new A(Dynamic);
        B b = new B(Dynamic);
        a.start();
        b.start();
        a.join();
        b.join();
//        a.setPriority(1);
//        b.setPriority(10);
        System.out.println(Dynamic.Getcount());
        System.out.println("Sara Kam ho Gya he me Main Thread hu ");

    }
}
