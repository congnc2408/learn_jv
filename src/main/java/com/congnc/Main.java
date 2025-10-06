package com.congnc;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main  implements  Runnable{
    public static Thread t1;
    public static Main obj;
    public static void main(String[] args) {
//            MyThread thread1 = new MyThread("Thread1");
//            MyThread thread2 = new MyThread("Thread2");
//            MyThread thread3 = new MyThread("Thread3");
//
//            thread1.start();
//            thread2.start();
//            thread3.start();
//
//            try {
//                thread1.join();
//                thread2.join();
//                thread3.join();
//
//            }catch (Exception e){
//                System.out.println("Main thread interrupted");
//            }
//        System.out.println("All threads have finished");
//        --------------------------------------------------------
        obj = new Main();
        t1 = new Thread(obj);

        System.out.println("The state of thread t1 after spawning it - " + t1.getState());

        t1.start();
        System.out.println("The state of thread t1 after invoking the method start() on it - " + t1.getState());

    }

    @Override
    public void run() {
        ABC myObj = new ABC();
        Thread t2 = new Thread(myObj);

        System.out.println("The state of thread t2 after spawning it - " + t2.getState());

        t2.start();

        System.out.println("the state of thread t2 after calling the method start() on it - " + t2.getState());

        try {
            Thread.sleep(20000);
            System.out.println("After 20s");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("The state of thread t2 after invoking the method sleep() on it - " + t2.getState());

        try {
            t2.join();
            System.out.println("T2 Joined");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("The state of thread t2 when it has completed it's execution - " + t2.getState());
    }
}