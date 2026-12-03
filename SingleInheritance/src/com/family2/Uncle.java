package com.family2;

import family1.Grandfather;

public class Uncle  extends Grandfather   {

	public static void main(String[] args) {
		Grandfather g1=new Grandfather();
//		g1.vehicle(); //This protected  access pecifier are used in another package 
//		g1.home();; //This  default access pecifier are used in another package
		g1.surname();
		
		Uncle u1 = new Uncle();
        u1.vehicle();    
//        u1.home(); default asalya mule another package madhe ny use hott
		//g1.gold_assest();	//Unable to access private method in another class and package	
	}
	
}
