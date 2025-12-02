package demo.com.practice.java;

public class CountDigtsInInteger {

	public static void main(String[] args) {
		int num = 134134;
		int count = 0;
		
		while(num != 0) {
			
			num = num/10;
			count ++;
		}
		
		System.out.println("Total digits in the given integers are :  " + count);

	}

}
