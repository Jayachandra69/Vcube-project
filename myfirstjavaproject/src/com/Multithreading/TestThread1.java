package com.Multithreading;

public class TestThread1 extends Thread{

	public static void main(String[] args) {

		System.out.println(Thread.currentThread());
		TestThread1 t1 = new TestThread1();
		t1.start();
		
		for(int i=0;i<=10;i++) {
			System.out.println("Main :" + i);
		}
	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		for(int i=0;i<=10;i++) {
			System.out.println("run :" + i);
		}
	}
}
