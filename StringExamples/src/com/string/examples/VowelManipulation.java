package pkg1;

import java.io.*;

public class VowelManipulation {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter a String: ");
		String s = br.readLine();
		char[] ch = new char[s.length()];
		
		for(int i=0; i<s.length(); i++) {
			ch[i]= s.charAt(i);
			if(ch[i] =='a' || ch[i] == 'i') {
				ch[i]='*';
			}
		}
		System.out.println(ch);
		
	}

}
