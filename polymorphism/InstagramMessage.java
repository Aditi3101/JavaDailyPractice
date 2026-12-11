package com.polymorphism;

public class InstagramMessage extends Message{
	
	String msg="Instagram";

	@Override
	public void sendMessage(String msg) {
		this.msg=msg;
		System.out.println("Instagram Msg"+msg);
	}
}
