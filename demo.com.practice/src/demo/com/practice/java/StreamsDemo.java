package demo.com.practice.java;

import java.util.Arrays;
import java.util.List;

public class StreamsDemo {
	
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(1,23,24,44,25,25,255);
		
		long count = asList.stream().filter(n->n%2==0).count();
		System.out.println(count);
		
		
		
	}

}
