package com.monitor.export.service;

import com.monitor.export.config.ConfigLoader;

import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailService {

	public static void sendAlert(String subject, String body) {

	    try {
	        Session session = Session.getInstance(getMailProperties());

	        Message message = new MimeMessage(session);
	        message.setFrom(new InternetAddress(ConfigLoader.get("mail.from")));
	        message.setRecipients(
	                Message.RecipientType.TO,
	                InternetAddress.parse(ConfigLoader.get("mail.to"))
	        );
	        message.setSubject(subject);

	        // 🔴 Importance headers (correct)
	        message.setHeader("X-Priority", "1");
	        message.setHeader("Priority", "urgent");
	        message.setHeader("Importance", "high");

	        // HTML body
	        message.setContent(body, "text/html; charset=UTF-8");

	        // ✅ FORCE header commit
	        message.saveChanges();

	        Transport.send(message);

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to send alert email", e);
	    }
	}


    /**
     * Builds SMTP properties from config.properties
     */
    private static Properties getMailProperties() {

        Properties props = new Properties();

        props.put("mail.smtp.host", ConfigLoader.get("mail.smtp.host"));
        props.put("mail.smtp.port", ConfigLoader.get("mail.smtp.port"));

        // No auth, no TLS (as per your environment)
        props.put("mail.smtp.auth", "false");
        props.put("mail.smtp.starttls.enable", "false");

        return props;
    }
}
