package Main;

import java.util.Arrays;

public class Check_Two_Strings_Are_Anagrams {

	public static void main(String[] args) {
		
		String str1 = "heart";
		String str2 ="earth";
		
		char[] a= str1.toCharArray();
		char[] b= str2.toCharArray();
		
		Arrays.sort(a);
		Arrays.sort(b);
		
	if(Arrays.equals(a, b)) {
		System.out.println("Anagram");
	}else {
		System.out.println("Not Anagram");
	}
	}

}
