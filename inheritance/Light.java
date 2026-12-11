package com.inheritance;

public class Light {
	public static void main(String[] args) {

		LED l1 = new LED();
		LCD l2 = new LCD();
		TubeLight l3 = new TubeLight();
		
		l1.On();
		l1.Off();
		
		l2.On();
		l2.Off();
		
		l3.On();
		l3.Off();

	}

}
