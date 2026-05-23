package com.tuit.tuitbox.service.impl;

import com.tuit.tuitbox.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    public void sendWelcomeEmail(String toEmail, String name, String role) {
        if (mailSender == null) {
            System.out.println("[Email Simulation] SMTP server is not fully configured. Email would be sent to: " + toEmail);
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("yadhuc700@gmail.com");
            message.setTo(toEmail);
            message.setSubject("Welcome to TuitBox!");
            message.setText("Dear " + name + ",\n\n" +
                    "Welcome to TuitBox — the AI-Powered learning companion built for families! We are thrilled to have you join us as a " + role.toLowerCase() + ".\n\n" +
                    "With TuitBox, you can stay seamlessly connected to your child's progress, track attendance check-ins, view learning trend forecasts, and stay updated with teachers — all in one clean place.\n\n" +
                    "If you have any questions or feedback, feel free to reach out to us at any time.\n\n" +
                    "Best regards,\n" +
                    "The TuitBox Team");

            mailSender.send(message);
            System.out.println("Welcome email successfully sent to " + toEmail);
        } catch (Exception e) {
            System.err.println("Failed to send welcome email to " + toEmail + ": " + e.getMessage());
        }
    }

}
