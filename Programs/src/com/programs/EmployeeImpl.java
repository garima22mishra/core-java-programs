package com.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeImpl {

	public static void main(String[] args) {
		
		Employee e1 = new Employee() {
			public void getName() {
				System.out.println("Garima");
			}
		};

		e1.getName();
		
		Employee e2 = () -> System.out.println("Shubham");
		e2.getName();
		
		int[] array = {1,2,3,4,5};
		int sum = Arrays.stream(array).filter(n -> n%2 ==0).sum();
		System.out.println(sum);
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,4322,9,0,5,44,23,433,0,12,2);
		
		List<Integer> filteredList = list.stream()
		.filter(n -> n%2 == 0)
		.map(n -> n/2)
		.distinct()
		.sorted((a,b) -> (b-a))
		.limit(4)
		.skip(1)
		.collect(Collectors.toList());
		
		System.out.println(filteredList);
		
		List<Integer> collect = Stream.iterate(0, n -> n+1)
		.limit(101)
		.skip(1)
		.filter(x -> x%2 ==0)
		.map(x -> x/10)
		.sorted()
		.peek(x -> System.out.println(x))
		.collect(Collectors.toList());
		
		System.out.println(collect);
	}

}
