package com.string.examples;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StringOperations {

	public static String replaceCharacters(String str, char ch) {
		if (str == null) {
			return "String is null";
		}

		return str.replaceAll(Character.toString(ch), "");
	}

	public static String reverse(String str) {
		int length = str.length();

		if (length == 0) {
			return "String is empty";
		}

		StringBuilder sb = new StringBuilder();

		for (int i = length - 1; i >= 0; i--) {
			char ch = str.charAt(i);

			sb = sb.append(ch);
		}

		return sb.toString();
	}

	public static HashMap<Character, Integer> charCalculator(String str) {

		int length = str.length();

		HashMap<Character, Integer> result = new HashMap<>();

		for (int i = 0; i < length; i++) {

			char ch = str.charAt(i);

			if (result.containsKey(ch)) {
				result.put(ch, result.get(ch) + 1);
			} else {
				result.put(ch, 1);
			}
		}

		return result;
	}

	public static boolean isAnagram(String s1, String s2) {
		
		if(s1.length() != s2.length())
			return false;
		
		char[] charArray1 = s1.toCharArray();
		char[] charArray2 = s2.toCharArray();
		
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		
		return Arrays.equals(charArray1, charArray2);
		
	}
	
	public static boolean isPalindrome(String s) {
		
		int l = s.length();
		int j = l-1;
		
		for(int i=0;i<l/2;i++) {
			
			if(s.charAt(i) != s.charAt(j)) {
				return false;
			}
			
			j--;
		}
		
		return true;
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		String s = "Nitin";
		char ch = 'a';
		String result = StringOperations.replaceCharacters(s, ch);
		System.out.println("Old String: " + s + ", New String: " + result);

		System.out.println("Reversed String is: " + StringOperations.reverse(s));

		HashMap<Character, Integer> charMap = StringOperations.charCalculator(s);

		for (Map.Entry<Character, Integer> entry : charMap.entrySet()) {
			System.out.println(" " + entry.getKey() + ": " + entry.getValue());
		}
		
		boolean anagram = StringOperations.isAnagram("john", "njoh");
		System.out.println(anagram);
		
		boolean isPalindrome = StringOperations.isPalindrome("nitin");
		System.out.println(isPalindrome);
	}

}
