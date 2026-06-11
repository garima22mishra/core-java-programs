package pkg1;

//import java.util.*;
import java.io.*;

public class Length {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter a string to find its length: ");
		String s = br.readLine();
		char ch[]= s.toCharArray();
		int count=0;
		
		for(@SuppressWarnings("unused") char i:ch) {
			count++;
		}
		System.out.println(count);
		br.close();
	}

}
