package com.polymorphism;

public class WhatsappMessage extends Message {

	String msg="Whatsapp";
	

	@Override
	public void sendMessage(String msg) {
		this.msg=msg;
		System.out.println("Wp Msg"+msg);
	}

}
