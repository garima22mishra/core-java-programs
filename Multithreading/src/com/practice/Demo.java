package com.practice;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int[] temp = new int[3];
		int i=0;
		
		while (num>=1 && i <3) {
			temp[i] = num%10;
			System.out.println("digit : "+temp[i]);
			i++;
			num = num/10;
			System.out.println("remaining number : "+num);
		}
		
		for(int j=0;j<3;j++) {
			System.out.println(temp[j]);
		}
		
		boolean result = (temp[0]+temp[2] == temp[1]) ? true: false;
		
		System.out.println(result);
		
		sc.close();
	} 
}
