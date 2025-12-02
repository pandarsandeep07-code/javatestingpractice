package demo.com.practice.java;

public class Fibnoccis {

	public static void main(String[] args) {
		int a = 0;
		int b = 1;
		int count = 10;
		System.out.print(a + " " + b + " " + " ");
		for (int i = 1; i <= count; i++) {
			int c = a + b;
			System.out.print(c + " ");
			a = b;
			b = c;

		}

	}

}
