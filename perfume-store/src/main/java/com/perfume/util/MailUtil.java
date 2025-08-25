package com.perfume.util;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class MailUtil {
    private static final Properties appProps = new Properties();

    static {
        try (InputStream input = MailUtil.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input != null) {
                appProps.load(input);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void sendEmail(String to, String subject, String content) throws MessagingException {
        final String username = appProps.getProperty("MAIL_USER");
        final String password = appProps.getProperty("MAIL_PASSWORD");

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", appProps.getProperty("MAIL_HOST", "smtp.gmail.com"));
        props.put("mail.smtp.port", appProps.getProperty("MAIL_PORT", "587"));

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(username));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        message.setText(content);

        Transport.send(message);
    }
}

