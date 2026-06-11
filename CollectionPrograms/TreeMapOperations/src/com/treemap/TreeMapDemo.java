//Program to demonstrate the 2nd constructor
package com.treemap;

import java.util.*;

class SortId implements Comparator<Student>{
	public int compare(Student a,Student b) {
		
		return(a.name.compareTo(b.name));
		
	}
}
public class TreeMapDemo {
	void example() {
		TreeMap<Student,Integer> tm = new TreeMap<Student,Integer>(new SortId());
		
		tm.put(new Student(43,"Zoe"),1);
		tm.put(new Student(33,"John"), 2);
		for(Map.Entry<Student, Integer> i:tm.entrySet())
			System.out.println(i.getKey()+" "+i.getValue());
		
	}
	public static void main(String[] args) {
		TreeMapDemo obj = new TreeMapDemo();
		obj.example();

	}

}
