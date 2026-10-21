package Main;

public class reverseEachWord {

	public static void main(String[] args) {

			String str ="I Love Automation Testing";
			
			String[] words = str.split(" ");
			
			for(String word : words) {
				
				String rev = new StringBuilder(word).reverse().toString();
				
				System.out.print(rev + " ");
			}
	}

}
