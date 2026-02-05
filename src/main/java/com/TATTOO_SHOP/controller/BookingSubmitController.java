package com.TATTOO_SHOP.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.TATTOO_SHOP.entity.Booking;
import com.TATTOO_SHOP.service.BookingService;

@Controller
public class BookingSubmitController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    public String submitBooking(@ModelAttribute Booking booking) {

        bookingService.saveBooking(booking);

        return "redirect:/"; // or success page
    }
}
