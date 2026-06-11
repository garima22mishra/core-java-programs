package com.programs;

public class Patterns {

	public static void rightTriangle(int n) {
		for(int i=0;i<n;i++) {
			System.out.print(" ");
			for(int j=0;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void leftTriangle(int n) {
		for(int i=0;i<n;i++) {
			for(int j=2*(n-i); j>=0;j--) {
				System.out.print(" ");
			}
			for(int j=0;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	public static void pyramid(int n) {
		for(int i=0;i<n;i++) {
			for(int j=n-1;j>=i;j--) {
				System.out.print(" ");
			}
			for(int j=0;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Patterns.rightTriangle(5);
		Patterns.leftTriangle(5);
		Patterns.pyramid(5);

	}

}
