package com.weeksched;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailService {
    public static void sendEmail(String to, String subject, String messageText) {
        final String fromEmail = "REMOVED"; 
        final String password = "REMOVED"; // from Google App Passwords

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        // Creates a mail session with my Gmail credentials
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(fromEmail));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            msg.setSubject(subject);
            msg.setText(messageText + "\n\n\nSent at: " + new java.util.Date());
            Transport.send(msg);
            System.out.println("✅ Email sent to " + to);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        
    }
}