package com.congnc;

public class ABC implements Runnable{
    @Override
    public void run() {
        try {
            Thread.sleep(10000);
            System.out.println("After 10s ABC Class");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("The state of thread t1 while it invoked the method join() on thread t2 -" + Main.t1.getState());
        try {
            Thread.sleep(20000);
            System.out.println("After 20s ABC Class");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
