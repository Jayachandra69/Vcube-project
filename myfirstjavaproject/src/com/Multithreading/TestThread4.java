package com.Multithreading;
//Question) Which one is better
//->Creating thread using extends a thread !
//->Creating thread using implements runnable !!
//Answer)Creating thread using implements runnable because
//we can't extend multiple classes because of inheritance
//But we can implements an interface and extends a class same time !!
public class TestThread4 extends TestThread3 implements Runnable{

	public static void main(String[] args) {
		
	}

	@Override
	public void run() {
		
	}
}
