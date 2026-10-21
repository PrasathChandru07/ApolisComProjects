package Main;

public class palindrome {

	public static void main(String[] args) {

		String str = "AmmA";
		//level, radar, civic, refer, noon, wow, pop, appa, amma
		
		String rev = new StringBuilder(str).reverse().toString();
		
		if(str.equals(rev)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}

	}

}
