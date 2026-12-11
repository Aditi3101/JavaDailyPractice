package com.polymorphism;

public class Notification {
	public static void main(String[] arg) {
		
		String msg="Notification";
		
		WhatsappMessage wp=new WhatsappMessage();
		wp.sendMessage(msg);
		InstagramMessage ig=new InstagramMessage();
		ig.sendMessage(msg);
		EmailMessage em=new EmailMessage();
		em.sendMessage(msg);
	}

}
