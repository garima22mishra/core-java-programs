package pkg1;

import java.util.Scanner;

public class StrToChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string :");
		
		String s = sc.nextLine();
		char ch[]=new char[s.length()];
		for(int i = 0; i<s.length();i++) {
			ch[i]=s.charAt(i);
			System.out.print(ch[i]+ ",");
		}
		sc.close();
		
	}
	

}
