package com.programs;

public class EnumExample {

	enum Fruits{	
		Apple, Banana, Mango, Papaya, Grapes
	}
	
	public static void main(String[] args) {
		Fruits f = Fruits.Apple;
		System.out.println(f);
		
		Fruits b = Fruits.valueOf("Banana");
		System.out.println(b);
		
		Fruits[] values = Fruits.values();
		
		for(Fruits i : values)
			System.out.println(i);

		Week wk = Week.THURSDAY;
		wk.getValue(wk);
	}

}
