package com.newWebAPP.helper;

import java.util.Date;
import java.util.Properties;
import java.util.Random;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class SendOTP {

    public static String Veri_OTP(String email) {
    	
    	Random random=new Random();
    	String otp=String.format("%06d", random.nextInt(999999));
        String host = "smtp.gmail.com";  
        String from = "raaghav065@gmail.com"; 
        String password = "smneleeubnjawhkw";

        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(from));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email, false));
            msg.setSubject("Your OTP Code");
            msg.setSentDate(new Date());
            msg.setText("Hello Yash! Your OTP is: " + otp);

            Transport.send(msg);
            System.out.println("✅ Email sent successfully! OTP: " + otp);

        } catch (MessagingException mex) {
            System.out.println("❌ Send failed, exception: " + mex);
            mex.printStackTrace();
            return null;
        }
        return otp;
    }
}
