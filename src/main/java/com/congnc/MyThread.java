package com.congnc;

public class MyThread extends Thread{
    private  String threadName;

    public MyThread( String threadName) {
        this.threadName = threadName;
    }

    public void run(){
        for (int i =1; i<= 5; i++){
            System.out.println(threadName + " - Count: "+i);
            try {
                Thread.sleep(1000);
            }catch (Exception e){
                System.out.println(threadName + " interrupted");
                e.printStackTrace();
            }
        }
        System.out.println(threadName + " finished.");
    }
}
