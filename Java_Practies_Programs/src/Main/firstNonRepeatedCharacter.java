package Main;

public class firstNonRepeatedCharacter {

	public static void main(String[] args) {
		
		String str = "JavaProgramming";
		
		for(int i = 0; i< str.length(); i++) {
		
		char ch = str.charAt(i);
		
		if(str.indexOf(ch) == str.lastIndexOf(ch)) {
			System.out.println("First non-repeated: " + ch);
			break;
		}
		}
	}

}
