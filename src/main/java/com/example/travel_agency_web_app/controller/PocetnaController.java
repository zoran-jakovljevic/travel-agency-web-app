package com.example.travel_agency_web_app.controller;

import com.example.travel_agency_web_app.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PocetnaController {

    @Autowired
    private AuthService authService;

    @GetMapping("/pocetna")
    public String pocetna(HttpSession session) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        return "pocetna";
    }

    @GetMapping("/ponuda")
    public String ponuda(HttpSession session) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        return "ponuda";
    }
}
