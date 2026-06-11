package com.string.examples;

public class PrintPermutations {

	public static void print(String str, String str2) {
		int length = str.length();
		
		if(length == 0) {
			System.out.println(str2+ " ");
			return;
		}
		
		for(int i=0;i<length; i++) {
			char ch = str.charAt(i);
			
			String str3 = str.substring(0,i) + str.substring(i+1);
			
			print(str3, str2+ch);
		}
	}
	
	public static void main(String[] args) {
		String str = "CAT";
		
		PrintPermutations.print(str, "");

	}

}
