package com.programs;

/**
 * You are given a 0-indexed array of strings details. Each element of details provides information about a given passenger compressed into a string of length 15. 
The system is such that:

    The first ten characters consist of the phone number of passengers.
    The next character denotes the gender of the person.
    The following two characters are used to indicate the age of the person.
    The last two characters determine the seat allotted to that person.

Return the number of passengers who are strictly more than 60 years old.

 

Example 1:

Input: details = ["7868190130M7522","5303914400F9211","9273338290F4010"]
 * 
 *
 */
public class ProjectClass {

	public static void main(String[] args) {

		String[] str = {"7868190130M7522","5303914400F9211","9273338290F6110"};
		int count = 0;
		
		
		for(int i =0;i<str.length;i++) {
			String ch = str[i];
			
			String age = ch.substring(11,13);
			
			if( Integer.parseInt(age) > 60 ) {
				count+=1;
			}
		}
		
		System.out.println(count);
//		
//		select distinct(name) from Employee;
//		
//		
//		select name from Employee where name like 'A%';
		
		
	}

}
