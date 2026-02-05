package com.TATTOO_SHOP.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.TATTOO_SHOP.entity.Admin;
import com.TATTOO_SHOP.entity.Tattoo;
import com.TATTOO_SHOP.service.AdminService;
import com.TATTOO_SHOP.service.BookingService;
import com.TATTOO_SHOP.service.TattooService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminPageController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private TattooService tattooService;

    // 🔐 LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "admin-login";
    }

    // 🔐 LOGIN ACTION
    @PostMapping("/login")
    public String login(Admin admin, HttpSession session, Model model) {

        Admin loggedAdmin =
                adminService.login(admin.getUsername(), admin.getPassword());

        if (loggedAdmin == null) {
            model.addAttribute("error", "Invalid credentials");
            return "admin-login";
        }

        session.setAttribute("admin", loggedAdmin);
        return "redirect:/admin/dashboard";
    }

    // 📊 DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        model.addAttribute("bookings", bookingService.getAllBookings());
        model.addAttribute("tattoos", tattooService.getAllTattoos());
        return "admin-dashboard";
    }

    // ✅ APPROVE BOOKING
    @GetMapping("/approve/{id}")
    public String approveBooking(@PathVariable Long id, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        bookingService.approveBooking(id);
        return "redirect:/admin/dashboard";
    }

    // ➕ ADD TATTOO PAGE
    @GetMapping("/add-tattoo")
    public String addTattooPage(HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        return "add-tattoo";
    }

    // ➕ SAVE TATTOO
    @PostMapping("/add-tattoo")
    public String saveTattoo(Tattoo tattoo, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        tattooService.addTattoo(tattoo);
        return "redirect:/admin/dashboard";
    }

    // 🚪 LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
