// Creating a thread by extending Thread class
class MyThread extends Thread {

    public void run() {
        // logic of thread
        for(int i = 1; i <= 5; i++) {
            System.out.println("Thread is running: " + i);
        }
    }
}

public class  Multithreading{
    public static void main(String[] args) {
        MyThread t = new MyThread(); // create thread
        t.start();                   // start thread

        System.out.println("Main thread finished");
    }
}
