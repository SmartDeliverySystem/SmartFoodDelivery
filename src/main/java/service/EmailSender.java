package service;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailSender {

    public static void sendEmail(String recipientEmail, String subject, String body) {
        // قراءة البيانات من ملف .env الخارجي لعدم إظهار كلمة السر في الكود
        Dotenv dotenv = Dotenv.load();
        final String senderEmail = dotenv.get("SENDER_EMAIL");
        final String senderPassword = dotenv.get("SENDER_PASSWORD");

        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        // تشغيل الإرسال في Thread منفصل لكي لا يتوقف الكونسول أثناء الإرسال
        new Thread(() -> {
            try {
                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(senderEmail));
                message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
                message.setSubject(subject);
                message.setText(body);

                Transport.send(message);
            } catch (Exception e) {
                System.out.println("[Email Error] Failed to send email: " + e.getMessage());
            }
        }).start();
    }
}