package pkg1;

import java.io.*;

public class ReverseaString {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter a string :");
		String s = br.readLine();
		String s1 = "";
		for(int i=s.length()-1; i>=0;i--) {
			s1 =s1+ s.charAt(i);
		}
		System.out.println(s1);
	}

}
