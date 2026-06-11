package com.mapoperation;

import java.util.*;
import java.util.Map;

public class MapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,Integer> hs = new HashMap<>(); // Capacity: 17, Load Factor: 0.75
		hs.get("null");
		
		String s1="FB";
		String s2= "Ea";
		//s1 and s2 have same hashcode
		//System.out.println(s1.hashCode()+" "+s2.hashCode());
		hs.put(s1, 1);
		hs.put(s2, 2);
		
		//System.out.println(hs);
		
		hs.put("one", 1);
		hs.put("one", 2);	//value will be overridden
		hs.put("three", 3);
		hs.put("four", 4);
		/*
		System.out.println(hs.hashCode());
		System.out.println(hs.containsValue(1));
		System.out.println(hs.values());
		
		Set<Map.Entry<String, Integer>> map1 = hs.entrySet();
		System.out.println(map1);	//for set view of hashmap hs
		System.out.println(hs.entrySet()); // same as line no.31
		
		Set<String> keys = hs.keySet();
		System.out.println(keys); // for getting the set view of keys of hashmap hs
		System.out.println(hs.keySet());
		*/
		
		System.out.println(hs);
		//System.out.println(hs.size());
		hs.remove(s1);
		hs.remove(s2, 3);//the value of s2 is 2, it removes only if the value is 3.
		System.out.println(hs);
		
		//Traversal of Map
		for(Map.Entry<String, Integer> i :hs.entrySet()) {
			System.out.println(i.getKey()+" : " +i.getValue());
		}
		
		
	
	}
	

}
