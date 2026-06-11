package com.multithreading;

public class MTImpl {

	public static void main(String[] args) {
//		for(int i=0;i<8;i++) {
//			MTDemo t1 = new MTDemo();
//			System.out.println(t1.getState());
//			t1.start();
//			System.out.println(t1.getState());
//		}
		
		MTDemo t1 = new MTDemo("t1");
//		int priority = t1.getPriority();
//		System.out.println(priority);
//		System.out.println(t1.getName());
//		t1.setPriority(1);
//		priority = t1.getPriority();
//		System.out.println(priority);
		
		t1.start(); // t1 and t2 are user threads
		t1.setDaemon(true);
//		try {
//			t1.join();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		t1.interrupt();
//		System.out.println("Calling thread t2");
//		MTDemo t2 = new MTDemo("t2");
//		t2.start();
		System.out.println("Main done");
	}

}
