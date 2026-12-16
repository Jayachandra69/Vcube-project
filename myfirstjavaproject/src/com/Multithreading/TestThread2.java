package com.Multithreading;


class AudioThread extends Thread{
	
	@Override
	public void run() {
		for(int i=0;i<=10;i++){
			System.out.println("Audio :" + i);
		}
	}
}

class VideoThread extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=10;i++){
			System.out.println("Video :" + i);
		}
	}
}

class TimerThread extends Thread{
	
	@Override
	public void run() {
		for(int i=0;i<=10;i++){
			System.out.println("Timer :" + i);
		}
	}
	
}
public class TestThread2 extends Thread implements Runnable{

	public static void main(String[] args) {

		System.out.println("Main method Started !! ");
	
		AudioThread a1 =new AudioThread();
		VideoThread v1 =new VideoThread();
		TimerThread t1 =new TimerThread();
		a1.start();
		v1.start();
		t1.start();
		
		
		System.out.println("Main method ended !!");
	}
	
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("Hello" + i);
		}
	}
}
