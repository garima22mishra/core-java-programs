package pkg1;

import java.io.*;

public class ConcatString {
	public static void main(String args[]) throws Exception {
		BufferedReader sc = new BufferedReader(new InputStreamReader(System.in));
		/*
		System.out.println("Enter a string to concatenate");
		String[] s = sc.readLine().split(" ");
		char[] ch = new char[s.length];
		String s1= "";

		for(int i=0; i<s.length; i++) {
			ch[i] = s[i].charAt(0);
		}
		System.out.println(ch);
		for(int i=0; i<s.length; i++) {
			s1 = s1 +ch[i];
		}
		System.out.println(s1);
		*/
		/* second method:
		System.out.println("Enter string 1: ");
		String str1 = sc.readLine();
		System.out.println("Enter string 2: ");
		String str2 = sc.readLine();
		System.out.println(str1+str2);
		*/
		//Third Method
		System.out.println("Enter a string array: ");
		String[] str = sc.readLine().split(" ");
		String s1="";
		for(int i=0; i<str.length;i++) {
			s1 = s1+str[i];
		}
		System.out.println(s1);
		sc.close();
	}
}
