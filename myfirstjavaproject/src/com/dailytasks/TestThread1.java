package com.dailytasks;

public class TestThread1 implements Runnable{

	public static void main(String[] args) {

		TestThread1 t1 = new TestThread1();
		Thread t = new Thread(t1);
		t.start();
	}

	@Override
	public void run() {

		for(int i=0;i<=10;i++) {
			System.out.println("Run method called :" + i);
		}
	}
}
