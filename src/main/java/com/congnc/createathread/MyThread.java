package com.congnc.createathread;

public class MyThread  implements  Runnable{
    @Override
    public void run() {
        System.out.println("Now the thread is running ...");
    }

    public static void main(String[] args) {
        Runnable r1 = new MyThread();
        Thread th1 = new Thread(r1,"My neW thread");
        th1.start();
        String str = th1.getName();
        System.out.println(str);
    }
}
