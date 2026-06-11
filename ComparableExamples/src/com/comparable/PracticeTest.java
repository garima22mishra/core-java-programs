package com.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class PracticeTest{

	public static void main(String[] args) {
		Practice p1 = new Practice("Zen", 25, 332189);
		Practice p2 = new Practice("John", 34, 88563);
		Practice p3 = new Practice("Ken", 40, 88567);
		Practice p4 = new Practice("Harry", 23, 88569);
		Practice p5 = new Practice("Shawn", 39, 88561);
		Practice p6 = new Practice("John", 46, 88590);

		List<Practice> list = new ArrayList<>();
		list.add(p1);
		list.add(p2);
		list.add(p3);
		list.add(p4);
		list.add(p5);
		list.add(p6);
		
		Collections.sort(list, Practice.Custom);
		
		Iterator<Practice> it = list.iterator();
		
		while(it.hasNext()) {
			Practice obj = it.next();
			
			if(obj.getAge() > 35) {
				System.out.println("Removing from list: "+obj.toString());
				it.remove();
			}else {
				System.out.println(obj.toString());
			}
		}
	}

}
