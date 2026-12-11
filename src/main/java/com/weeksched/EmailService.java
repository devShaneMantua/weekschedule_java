package com.weeksched;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.InputStream;
import java.util.Properties;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

public class EmailService {
    
    private static Connection conn = DBConnection.getConnection();
    
    public static void sendEmail(String to, String subject, String messageText) {
        // Credentials are loaded from email.properties (git-ignored). See email.example.properties.
        Properties creds = new Properties();
        try (InputStream input = EmailService.class.getClassLoader().getResourceAsStream("email.properties")) {
            if (input == null) {
                System.err.println("email.properties not found; copy email.example.properties and fill it in.");
                return;
            }
            creds.load(input);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        final String fromEmail = creds.getProperty("email.username");
        final String password = creds.getProperty("email.password"); // Google App Password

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
    
    
    
    public static void sendUpdatesToStudents(String scheduleName, String section, String status ){
        
        // swing worker para mo work nalang sa background ang pag send sa emails.
        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground(){
                 
                    try{
                            String sql = "SELECT email FROM users WHERE section=?";
                            PreparedStatement stmt = conn.prepareStatement(sql);
                            stmt.setString(1, section);
                            ResultSet rs = stmt.executeQuery();

                            while(rs.next()){
                                String studentEmail = rs.getString("email");

                                String msg = status.equalsIgnoreCase("Cancelled") ? "Yehey! No class for " : "You have class for ";
                                String msgStatus = status.equalsIgnoreCase("Cancelled")? "NO CLASS" : "HAS CLASS";

                                sendEmail(studentEmail, scheduleName + ": " + msgStatus,  msg + scheduleName);

                            }

                            System.out.println("Students are notified");

                        } catch (Exception e){
                            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                        }

                     return null;
                }
            };
            worker.execute();
    }
}



