package com.congnc.createathread;

public class MyThread1 {
    public static void main(String[] args) {
        Thread t  = new Thread("My 01 thread");

        t.start();

        String str = t.getName();
        System.out.println(str);
    }
}
