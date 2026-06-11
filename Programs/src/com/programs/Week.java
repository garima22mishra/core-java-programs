package com.programs;

public enum Week {
	MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY ;
	
	Week() {
		System.out.println("Calling C'tor for "+ this.toString());
	}
	
	public void getValue(Week k) {
		System.out.println("Value of "+ k +" : "+k.ordinal());
	}
	
	public static void main(String[] args) {
		Week wk = Week.MONDAY;
		
		wk.getValue(wk);
	}
}
