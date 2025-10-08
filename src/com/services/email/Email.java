package com.services.email;

import java.util.Properties;
import javax.mail.internet.InternetAddress;
import javax.mail.MessagingException;

import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.MimeMessage;

public class Email {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		if (args.length < 2) {

			System.out.println("enter the recipient email and the msg");
			return;
		}

		final String toEmail = args[0];
		final String msgText = args[1];

		if (!validEmail(toEmail)) {
			System.out.println("Error: Invalid email address!");
			return;
		}

		final String username = "xxxxxxxx";
		final String password = "xxxx xxxx xxxx xxxx"; //write the pass from google pass application

		String host = "smtp.gmail.com";
		int port = 587;

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", String.valueOf(port));

		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {

			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(username));
			message.setRecipients(MimeMessage.RecipientType.TO, InternetAddress.parse(toEmail));
			message.setSubject("New Mail");
			message.setText(msgText);

			Transport.send(message);
			System.out.println("Message sent successfully!");

		} catch (MessagingException e) {
			e.printStackTrace();
		}
		
		String num="0790795595";
		System.out.println(validZainNum(num));
	}

//	
//	public static boolean validEmail(String email) {
//		try {
//			InternetAddress  emailadd=new InternetAddress (email);
//		emailadd.validate();
//		return true;}
//		catch(MessagingException e) {
//			return false;
//		}
//		
//	}

	public static boolean validEmail(String email) {
		String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" + "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
		if (email == null)
			return false;

		return email.matches(emailRegex);
	}

	
	
	public static boolean validZainNum(String number) {
		String zainNum="^079\\d{7}$";
		return number.matches(zainNum);
	}
}
