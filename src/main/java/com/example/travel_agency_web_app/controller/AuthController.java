package com.example.travel_agency_web_app.controller;

import com.example.travel_agency_web_app.model.Klijent;
import com.example.travel_agency_web_app.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String lozinka,
                        HttpSession session,
                        Model model) {
        boolean ok = authService.login(email, lozinka, session);
        if (ok) {
            return "redirect:/pocetna";
        }
        model.addAttribute("poruka", "Pogrešno uneta email adresa ili lozinka");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        authService.logout(session);
        return "redirect:/login";
    }

    @GetMapping("/registracija")
    public String registracijaPage() {
        return "registracija";
    }

    @PostMapping("/registracija")
    public String registracija(@RequestParam String ime_klijenta,
                               @RequestParam String prezime_klijenta,
                               @RequestParam String adresa_klijenta,
                               @RequestParam String broj_telefona,
                               @RequestParam String email,
                               @RequestParam String JMBG,
                               @RequestParam String lozinka,
                               Model model) {

        if (ime_klijenta.isBlank() || prezime_klijenta.isBlank() || adresa_klijenta.isBlank()
                || broj_telefona.isBlank() || email.isBlank() || JMBG.isBlank() || lozinka.isBlank()) {
            model.addAttribute("greska", "Niste popunili sva obavezna polja.");
            return "registracija";
        }

        Klijent k = new Klijent();
        k.setJmbg(JMBG);
        k.setImeKlijenta(ime_klijenta);
        k.setPrezimeKlijenta(prezime_klijenta);
        k.setAdresaKlijenta(adresa_klijenta);
        try { k.setBrojTelefona(Integer.parseInt(broj_telefona)); } catch (NumberFormatException e) {}
        k.setEmail(email);
        k.setLozinka(lozinka);

        boolean ok = authService.register(k);
        if (ok) {
            return "redirect:/login";
        }
        model.addAttribute("greska", "Došlo je do greške prilikom registrovanja.");
        return "registracija";
    }
}
