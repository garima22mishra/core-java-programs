package pkg1;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string ");
		String s = sc.nextLine();
		char ch [] = new char[s.length()];
		
		for(int i = 0; i< s.length();i++) {
			ch[i]= s.charAt(i);
		}
		System.out.println(ch);
		boolean b = palindromeChecker(ch);
		System.out.println(b);
		sc.close();
	}
	public static boolean palindromeChecker(char str[]) {
		int i=0,j=str.length-1;
		while(i<j) {
			if(str[i]!=str[j]) 
				return false;
			i++;
			j--;
		}
		return true;
	}
}
