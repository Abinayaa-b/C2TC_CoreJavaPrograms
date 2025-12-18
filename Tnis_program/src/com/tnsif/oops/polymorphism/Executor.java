package com.tnsif.oops.polymorphism;

public class Executor {
	public static void main(String[] args) {
		System.out.println("is 101 palindrome?"+Operations.ispalindrome(101));
		System.out.println("is 1321 palindrome?"+Operations.ispalindrome(1321));
		
		System.out.println("is racecaR palindrome?"+Operations.isplaindrome("racecaR"));
		System.out.println("is racecar palindrome?"+Operations.isplaindrome("racecar"));
	}

}
