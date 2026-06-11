package com.multithreading;

public class MultithreadingPractice {

	public static void main(String[] args) {
		
		MTDemo t1 = new MTDemo("t1");
		MTDemo t2 = new MTDemo("t2");
		MTDemo t3 = new MTDemo("t3");
		
		t1.setName("1");
		t2.setName("2");
		t3.setName("3");
		
		t1.setPriority(10);
		t2.setPriority(5);
//		t3.setPriority(0);
		
		t1.start();
		t2.start();
		t3.start();
	}

}
