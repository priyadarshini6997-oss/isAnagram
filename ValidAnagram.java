package com.index;

import java.util.Scanner;

public class ValidAnagram {
	public static boolean isAnagram(String s,String t) {
		if(s.length() != t.length()) {
			return false;
		}
		int[] count = new int[26];
		
		for(char c:s.toCharArray()) {
			count[c-'a']++;
		}
		for(char c:t.toCharArray()) {
			count[c-'a']--;
		}
		for(int i =0;i<26;i++) {
			if(count[i]!=0)
				return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first string: ");
		String s = sc.nextLine();
		System.out.println("Enter the second string: ");
		String t = sc.nextLine();
		boolean result = isAnagram(s,t);
		if(result) {
			System.out.println("True-It is an Annagram");
		}

	}

}
