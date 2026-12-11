package com.inheritance;

//Multilevel Inheritance
abstract class A {

	abstract void display();

}

abstract class B extends A {
	@Override
	void display() {
		System.out.println("In class display B");
	}
	abstract void display2();
}

class C extends B {
	@Override
	void display() {
		System.out.println("In class display C");
	}

	@Override
	void display2() {
		// TODO Auto-generated method stub
		
	}

}