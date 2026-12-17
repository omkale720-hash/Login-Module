package loginmodule.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOtp(String toEmail, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Login Verification OTP");

        message.setText(
            "Hello,\n\n" +
            "Your Login OTP is: " + otp +
            "\n\nThis OTP is valid for 5 minutes." +
            "\n\nDo not share this OTP with anyone."
        );

        mailSender.send(message);
    }
}