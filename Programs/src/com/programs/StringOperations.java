package com.programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.stream.Collectors;

public class StringOperations {

	public static void generatePermutations(String input) {
		generatePermutationsHelper("", input);
	}

	private static void generatePermutationsHelper(String prefix, String remaining) {
		int n = remaining.length();

		if (n == 0) {
			System.out.println(prefix); // Print the permutation when no characters remain
		} else {
			for (int i = 0; i < n; i++) {
				// Choose one character at a time and append it to the prefix
				String newPrefix = prefix + remaining.charAt(i);

				// Recursively generate permutations for the remaining characters
				String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
				generatePermutationsHelper(newPrefix, newRemaining);
			}
		}
	}
	
	public static char nonrepeatingCharacter(String s)
    {
        int l = s.length();
        int[] fi = new int[256];
        
        for(int i=0;i<256;i++) {
        	fi[i] = -1;
        }
        
        for(int i=0;i<l;i++) {
        	char ch = s.charAt(i);
        	if(fi[ch] == -1) {
        		fi[ch] = i;
        	}else {
        		fi[ch] = -2;
        	}
        }
        
        int res = Integer.MAX_VALUE;
        
        for(int i=0;i<256;i++) {
        	if(fi[i] >= 0)
        		res = Math.min(res, fi[i]);
        }
        return (res != Integer.MAX_VALUE)?s.charAt(res) : '$';
    }

	public static String printLargest(String[] arr) {
		Vector<String> vector = new Vector<>();
		
		for(String s : arr) {
			vector.add(s);
		}
		
		Collections.sort(vector, new Comparator<String>() {

			@Override
			public int compare(String x, String y) {
				String xy = x+y;
				String yx = y+x;
				
				return xy.compareTo(yx) > 0 ? -1 : 1;
			}
		});
		
		Iterator<String> it = vector.iterator();
		String result = "";
		
		while(it.hasNext()) {
			result+=it.next();
		}
		return result;
	}
	public static void main(String[] args) {
		String input = "aac"; // Replace with the string for which you want to find permutations
//		generatePermutations(input);
//		char ch = nonrepeatingCharacter("sslnkfdmtlxcttdczul");
//		System.out.println(ch);
//		String[] arr = {"54", "546", "548", "60"};
//		String largestString = printLargest(arr);
//		System.out.println(largestString);
//		List<Integer> list = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5));
//		list.add(6);
//		list.add(7);
//		System.out.println(list);
		
//		String str = "Hello,world,today,is,tuesday";
//		List<String> list = Arrays.stream(str.split(",")).collect(Collectors.toList());
//		System.out.println(list);
		
		int n = 534976;
		
		
	}
}
