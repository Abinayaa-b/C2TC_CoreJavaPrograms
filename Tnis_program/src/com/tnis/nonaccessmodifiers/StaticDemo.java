package com.tnis.nonaccessmodifiers;

public class StaticDemo {
	
	static int count;  //count variable name
	
	
	static { 
		//static block
		count = 20;
		System.out.println("Show the static count assigned:" + count);
		
	}
	
	static void show() {
		System.out.println("method run in static with static count of" + count);
	}
	
	public static void main(String[] args) {
		System.out.println("hi");
		show();
		count = 30; //reassigned
		System.out.println(count);
		 
	}
}
