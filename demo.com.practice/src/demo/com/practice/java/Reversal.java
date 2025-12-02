package demo.com.practice.java;

public class Reversal {

	public static void main(String[] args) {
		String s = "sandeep";
		System.out.println(s.length());

		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);

		}

		System.out.println(rev);

	}

}
