package Main;

public class reverseString {

	public static void main(String[] args) {
		
		String str = "Selenium";
		
		String rev = new StringBuilder(str).reverse().toString();
		
		System.out.println(rev);

	}

}
