package com.example.travel_agency_web_app.controller;

import com.example.travel_agency_web_app.model.Klijent;
import com.example.travel_agency_web_app.service.AuthService;
import com.example.travel_agency_web_app.service.KlijentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class ProfilController {

    @Autowired
    private AuthService authService;

    @Autowired
    private KlijentService klijentService;

    @GetMapping("/profil")
    public String profil(HttpSession session, Model model) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        String jmbg = (String) session.getAttribute("JMBG");
        Optional<Klijent> klijent = klijentService.findByJmbg(jmbg);
        klijent.ifPresent(k -> model.addAttribute("klijent", k));
        return "profil";
    }

    @PostMapping("/profil")
    public String updateProfil(@RequestParam(required = false) String adresa_klijenta,
                               @RequestParam(required = false) String broj_telefona,
                               @RequestParam(required = false) String email,
                               HttpSession session,
                               Model model) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }

        String jmbg = (String) session.getAttribute("JMBG");
        boolean ok = klijentService.updateKlijent(jmbg, adresa_klijenta, broj_telefona, email);

        Optional<Klijent> klijent = klijentService.findByJmbg(jmbg);
        klijent.ifPresent(k -> model.addAttribute("klijent", k));

        if (ok) {
            model.addAttribute("notifikacija", "Podaci su uspešno ažurirani");
            model.addAttribute("notifikacijaTip", "tacno");
        } else {
            model.addAttribute("notifikacija", "Došlo je do greške pri ažuriranju");
            model.addAttribute("notifikacijaTip", "greska");
        }
        return "profil";
    }
}
