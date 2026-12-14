package ch13;

public class SynchronizedEx {
    public static void main(String[] args) {
        SyncObject obj = new SyncObject();
        Thread th1 = new WorkerTherad("1", obj);
        Thread th2 = new WorkerTherad("2", obj);
        th1.start();
        th2.start();
    }    
}
class SyncObject {
    int sum = 0;
    synchronized void add() {
        int n = sum;
        Thread.currentThread().yield();
        n += 10;
        sum = n;
        System.out.println(Thread.currentThread().getName() + " : " + sum);
    }
}
class WorkerTherad extends Thread {
    SyncObject sObj;
    WorkerTherad(String name, SyncObject sObj) {
        super(name);
        this.sObj = sObj;
    }
    public void run() {
        int i = 0;
        while (i < 10) {
            sObj.add();
            i++;
        }
    }
}
