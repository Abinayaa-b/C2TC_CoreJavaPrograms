package com.tnsif.oops.inheritance;



class A{
	void display() {
		System.out.println("hello abii!!");
	}
}

class B extends A{
	
}

class C extends A{
	
}

class D extends C{
	
}

public class InheritanceDemo {

	public static void main(String[] args) {
		A obj = new A();
		obj.display();
		
		C obj1 = new C();
		obj1.display();
		
		D obj2 = new D();
		obj2.display();
		
		System.out.println(obj instanceof A); //tells who owns the obj
		System.out.println(obj instanceof C);
	

	}

}
