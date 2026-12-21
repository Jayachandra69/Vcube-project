package com.Multithreading;
/// Producer Consumer problem !!
//IllegalMonitorStateException - Thrown to indicate that a thread has attempted 
//to wait on an object's monitor or to notify other threads waiting on 
//an object's monitor without owning the specified monitor.
class Service{
	
	int i=0;
	boolean status = false;
	public synchronized void put(int i) throws InterruptedException {
		while(status) {
			wait();
		}
		this.i=i;
		System.out.println("PUT :" +i);
		status = true;
		notify();
	}
	
	public synchronized void get() throws InterruptedException {
		while(!status) {
			wait();
		}
		System.out.println("GET :" +i);
		status = false;
		notify();
	}
}

class Producer implements Runnable{

	Service s;
	Producer(Service s){
		this.s = s;
		Thread t = new Thread(this,"Producer");
		t.start();
	}
	@Override
	public void run() {
		int i=0;
		while(true) {
			try {
				s.put(i++);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}	
}

class Consumer implements Runnable{

	Service s;
	Consumer(Service s){
		this.s = s;
		Thread t = new Thread(this,"Consumer");
		t.start();
	}
	@Override
	public void run() {
		while(true) {
			try {
				s.get();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
}

public class TestSyncronization01 {

	public static void main(String[] args) {

		Service s = new Service();
		Producer p = new Producer(s);
		Consumer c = new Consumer(s);
	}
}
