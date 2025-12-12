package email;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class MailCarrier {

    private static final String GMAIL_SMTP_HOST = "smtp.gmail.com";
    private static final String GMAIL_SMTP_PORT = "587";

    private String senderAddress;
    private String senderAppPassword;
    private String recipientAddress;
    private String subject;
    private String body;

    public MailCarrier() {

    }

    public MailCarrier(String senderAddress, String senderAppPassword, String recipientAddress) {
        this.senderAddress = senderAddress;
        this.senderAppPassword = senderAppPassword;
        this.recipientAddress = recipientAddress;
    }

    public MailCarrier(String senderAddress, String senderAppPassword, String recipientAddress, String subject, String body) {
        this.senderAddress = senderAddress;
        this.senderAppPassword = senderAppPassword;
        this.recipientAddress = recipientAddress;
        this.subject = subject;
        this.body = body;
    }

    public String getSenderAddress() {
        return senderAddress;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    private String getSenderAppPassword() {
        return senderAppPassword;
    }

    public void setSenderAppPassword(String senderAppPassword) {
        this.senderAppPassword = senderAppPassword;
    }

    public String getRecipientAddress() {
        return recipientAddress;
    }

    public void setRecipientAddress(String recipientAddress) {
        this.recipientAddress = recipientAddress;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    private Session createSmtpSession() {
        Properties props = createSmtpProperties();
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(getSenderAddress(), getSenderAppPassword());
            }
        });

        return session;
    }

    public Message createMessage( String senderAddress, String recipientAddress,
                                  String subject, String body)
            throws MessagingException {

        this.senderAddress = senderAddress;
        this.recipientAddress = recipientAddress;
        this.subject = subject;
        this.body = body;

        Session session = createSmtpSession();
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(senderAddress));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientAddress));
        message.setSubject(subject);
        message.setText(body);
        return message;

    }

    public Message createMessage()
            throws MessagingException {
        Session session = createSmtpSession();
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(getSenderAddress()));
        message.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse(
                        getRecipientAddress()
                )
        );
        message.setSubject(getSubject());
        message.setText(getBody());
        return message;

    }

    public void sendMessage() throws MessagingException {
        Transport.send(createMessage());
    }

    private Properties createSmtpProperties() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", GMAIL_SMTP_HOST);
        props.put("mail.smtp.port", GMAIL_SMTP_PORT);
        return  props;
    }

}
