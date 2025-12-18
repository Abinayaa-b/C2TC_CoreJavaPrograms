package com.tnsif.oops.encapsulation;

public class OopsConceptDemo {
	
	
//	variable declaration or data member, say data member instaed of variable
	private int serialNum;
	private String name; //private can be accessed only inside the class
	private int age;
	
	
//	right click > sourcse> generate getter and setter
	
	public int getSerialNum() {
//		get input
		return serialNum;
	}
	public void setSerialNum(int serialNum) {
//		place in correct position
		this.serialNum = serialNum;
		//this keyword refer to current obj
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "OopsConceptDemo [Serial Number=" + serialNum + " , " +"name = " +name + ",age =" + age+"]";
	}

}



//variables
//methods
//@override