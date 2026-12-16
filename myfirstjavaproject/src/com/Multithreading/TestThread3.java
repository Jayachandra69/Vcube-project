package com.Multithreading;

public class TestThread3 implements Runnable{

	public static void main(String[] args) {

		System.out.println("Main method started !!");
		TestThread3 t1 =new  TestThread3();
		Thread t = new Thread(t1);
		t.start();
		
		for(int i=0;i<=10;i++) {
			System.out.println("Main :" + i);
		}
	}

	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("run :" + i);
		}
	}

}
