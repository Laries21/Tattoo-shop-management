package com.TATTOO_SHOP.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    @Override
    public void sendBookingApprovedEmail(
            String to,
            String customerName,
            String tattooName,
            double price,
            String bookingDate
    ) {
        String body =
                "Hi " + customerName + ",\n\n" +
                "✅ Your tattoo booking is APPROVED!\n\n" +
                "Tattoo: " + tattooName + "\n" +
                "Price: ₹" + price + "\n" +
                "Date: " + bookingDate + "\n\n" +
                "Tattoo Shop Team";

        sendEmail(to, "Booking Approved ✅", body);
    }

    @Override
    public void sendBookingPendingEmail(
            String to,
            String customerName,
            String tattooName,
            String bookingDate
    ) {
        String body =
                "Hi " + customerName + ",\n\n" +
                "🕒 Your tattoo booking is PENDING.\n\n" +
                "Tattoo: " + tattooName + "\n" +
                "Date: " + bookingDate + "\n\n" +
                "We will notify you once it is approved.\n\n" +
                "Tattoo Shop Team";

        sendEmail(to, "Booking Received 🕒", body);
    }
}
