package demo.com.practice.java;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CharCount {

	public static void main(String[] args) {

		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		String input = "sandeep pandar java";
		String replace = input.replace(" ", "");
		System.out.println(replace);
		
		for (char ch : replace.toCharArray()) {
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);
			}
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : "+ entry.getValue());

		}

	}

}
