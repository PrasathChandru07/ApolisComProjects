package Main;

import java.util.Scanner;

public class findOddorEvennumber {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any Number: ");
		int number = scanner.nextInt();
		
		if(number % 2== 0) {
			System.out.println(number + " is Even. ");
		}else {
			System.err.println(number +" is Odd. ");
		}

	}

}
