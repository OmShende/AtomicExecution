package com.sharedresource;

public class AtomicExecution {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();

        Thread t1 = new Thread(() -> {
            for (int i=0;i<100;i++) {
                sharedResource.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i=0;i<100;i++) {
                sharedResource.increment();
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
        }
        System.out.println(sharedResource.get());
    }
}
