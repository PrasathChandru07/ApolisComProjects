package Main;

public class removeDuplicateCharacters {

	public static void main(String[] args) {
		
		String str = "JavaProgramming";
		String result ="";
		
		for(char ch : str.toCharArray()) {
			if(!result.contains(String.valueOf(ch))) {
				result += ch;
			}
		}
		System.out.println(result);
	}

}
