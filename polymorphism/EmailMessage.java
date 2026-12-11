package com.polymorphism;

public class EmailMessage extends Message {
	
	String msg="Email";
	
	@Override
	public void sendMessage(String msg) {
		this.msg=msg;
		System.out.println("email Msg"+msg);
	}

}
