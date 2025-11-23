package sn.master1.springboot.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import sn.master1.springboot.service.interf.NotificationInterface;

import java.io.File;

@Service
public class NotificationInterfaceImpl implements NotificationInterface {


    private final JavaMailSender emailSender;

    public NotificationInterfaceImpl(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }


    @Override
    public void sendSimpleMessage(String to, String subject, String text, String attachment) {

        try {
           /* SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("makloprof@gmail.com");
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            emailSender.send(message);*/
            MimeMessage message = emailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom("noreply@baeldung.com");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);

            FileSystemResource file
                    = new FileSystemResource(new File(attachment));
            helper.addAttachment("Invoice.jpg", file);

            emailSender.send(message);
        }catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'email send" + e.getMessage());
        }
    }
}
