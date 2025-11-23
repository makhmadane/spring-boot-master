package sn.master1.springboot.service.interf;

public interface NotificationInterface {
    void sendSimpleMessage(String to, String subject, String text, String attachment);
}
