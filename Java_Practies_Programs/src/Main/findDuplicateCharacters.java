package Main;

import java.util.HashMap;
import java.util.Map;

public class findDuplicateCharacters {

	public static void main(String[] args) {
		
		String str = "JavaProgramming";
		
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		
		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
			if(entry.getValue() > 1) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}
		}
	}

}
