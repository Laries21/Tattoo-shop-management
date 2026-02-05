package com.TATTOO_SHOP.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.TATTOO_SHOP.service.TattooService;

@Controller
public class ViewController {

    @Autowired
    private TattooService tattooService;

    // 🏠 HOME PAGE
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("tattoos", tattooService.getAllTattoos());
        return "home";   // templates/home.html
    }

    // 🎨 ALL TATTOOS PAGE
    @GetMapping("/tattoos")
    public String tattoos(Model model) {
        model.addAttribute("tattoos", tattooService.getAllTattoos());
        return "tattoos";   // templates/tattoos.html
    }
}
