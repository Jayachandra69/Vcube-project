package com.dailytasks;

class Thread1 implements Runnable{

	@Override
	public void run() {

		for(int i=1;i<=20;i++) {
			System.out.println("Thread 1 :" + i);
		}
	}	
}

class Thread2 implements Runnable{

	@Override
	public void run() {

		for(int i=21;i<=40;i++) {
			System.out.println("Thread 2 :" + i);
		}
	}
}

class Thread3 implements Runnable{
	
	@Override
	public void run() {

		for(int i=41;i<=60;i++) {
			System.out.println("Thread 3 :" + i);
		}
	}
}

public class TestThreadJoining{

	public static void main(String[] args) throws InterruptedException {
		
		Thread t1 = new Thread(new Thread1());
		Thread t2 = new Thread(new Thread2());
		Thread t3 = new Thread(new Thread3());
		
		t1.start();
		t1.join();
		
		t2.start();
		t2.join();
		
		t3.start();
		t3.join();
	}
}
