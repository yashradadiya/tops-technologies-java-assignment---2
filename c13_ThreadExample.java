// ThreadExample.java
class Worker extends Thread {
    private String name;
    Worker(String n){ name = n; }
    public void run(){ for(int i=0;i<3;i++) System.out.println(name + " working " + i); }
}
public class ThreadExample {
    public static void main(String[] args) throws InterruptedException {
        Worker w1 = new Worker("T1"); Worker w2 = new Worker("T2");
        w1.start(); w2.start();
        w1.join(); w2.join();
        System.out.println("Threads finished.");
    }
}
