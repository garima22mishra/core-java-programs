package pkg1;

import java.io.BufferedReader;
import java.io.InputStreamReader;

//import for Scanner and other utility classes
import java.util.*;
import java.math.*;

//Warning: Printing unwanted or ill-formatted data to output will cause the test cases to fail
/*
class practice {
  public static void main(String args[] ) throws Exception {
	  /*
      //BufferedReader
      //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      Scanner br = new Scanner(System.in);
      int p= 2;
      int[][] a =new int[p][2];
      for(int j =0; j<p; j++) {
    	  for(int i =0; i<2; i++){
              a[j][i] = br.nextInt(); 
              
    	  }  
      }
      
	  
	  Scanner sc = new Scanner(System.in);
	  /*
	  BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      while(sc.hasNextLine()){     
          String[] a = br.readLine().split(" ");
          a[0] = a[0].trim();
          a[1] = a[1].trim();
          int b[] = new int[2];
          b[0] = Integer.parseInt(a[0]);
          b[1] = Integer.parseInt(a[1]);
          
          System.out.println(b[0]+b[1]);
          
     }
      
	  int num = sc.nextInt();
	  int ans = fact(num);
	  System.out.println(ans);
  }

private static int fact(int num) {
	 
	if(num == 0)
		return 1;
	else
		return num*fact(num-1);
	}
}

*/
	  public class practice 
	  { 
	      public static void printStars(int n) 
	      { 
	    	  int i, j;  
	          for(i=0; i<n; i++) //outer loop for number of rows(n)
	          { 
	          for(j=2*(n-i); j>=0; j--) // inner loop for spaces 
	              {           
	                  System.out.print(" "); // printing space
	              } 
	              for(j=0; j<=i; j++) //  inner loop for columns
	              {       
	                  System.out.print("* "); // print star
	              }           
	              System.out.println(); // ending line after each row
	          } 
	      } 
	      public static void main(String args[]) 
	      { 
	          int n = 5; 
	          printStars(n); 
	      } 
	  }