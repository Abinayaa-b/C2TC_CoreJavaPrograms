//driver class
//main fumction class


package com.tnsif.oops.encapsulation;

public class EncapsulationDemo {
	public static void main(String[] args) {
		
		OopsConceptDemo obj = new OopsConceptDemo();  //object is created for that class ,so private is working
		obj.setSerialNum(101);
		obj.setName("abi");
		obj.setAge(20);
		System.out.println(obj);
	}

}


