package com.hashtableoperations;

import java.util.*;

public class HashtableDemo {
	public static void main(String[] args) {
		Hashtable<Integer,Integer> hs = new Hashtable<>(); // initial capacity = 11, load factor =0.75
		hs.put(1, 1);
		hs.put(2, 4);
		hs.put(3, 9);
		hs.put(4, 16);
		hs.put(5, 25);
		
		Iterator<Integer> obj = hs.keySet().iterator();
		while(obj.hasNext()) {
			int i=obj.next();
			System.out.println(i+" "+hs.get(i));
		}
	}
}
