package com.nit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalTime;

@Controller
public class WishController {

    @GetMapping("/wish")
    public String getWishMessage(Model model) {
        LocalTime now = LocalTime.now();
        int hour = now.getHour();

        String message;
        if (hour < 12) {
            message = "🌞 Good Morning!--sachin";
        } else if (hour < 17) {
            message = "☀️ Good Afternoon!---sachin";
        } else if (hour < 21) {
            message = "🌆 Good Evening!--sachin";
        } else {
            message = "🌙 Good Night!--Sachin";
        }

        model.addAttribute("wishMessage", message);
        return "wish2";  // thymeleaf template
    }
}
