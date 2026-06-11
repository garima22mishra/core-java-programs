package com.multithreading;

public class MTDemo extends Thread{

	public MTDemo(String name) {
		super(name);
	}

	@Override
	public void run() {
		try {
			for(; ;) {
				System.out.println(" "+ Thread.currentThread().getName());
//				Thread.sleep(1000);
				Thread.yield();
			}
		}catch(Exception e) {
			System.out.println("Thread is interrupted: "+e);
		}
	}
}

