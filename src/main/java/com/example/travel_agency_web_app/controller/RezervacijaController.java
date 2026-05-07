package com.example.travel_agency_web_app.controller;

import com.example.travel_agency_web_app.model.Katalog;
import com.example.travel_agency_web_app.model.Rezervacija;
import com.example.travel_agency_web_app.service.AuthService;
import com.example.travel_agency_web_app.service.RezervacijaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class RezervacijaController {

    @Autowired
    private AuthService authService;

    @Autowired
    private RezervacijaService rezervacijaService;

    @GetMapping("/rezervacije")
    public String rezervacije(HttpSession session, Model model,
                              @RequestParam(required = false) String message) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        String jmbg = (String) session.getAttribute("JMBG");
        List<Rezervacija> lista = rezervacijaService.getByJmbg(jmbg);
        model.addAttribute("rezervacije", lista);
        model.addAttribute("jmbg", jmbg);
        if ("success".equals(message)) {
            model.addAttribute("successMsg", "Rezervacija je uspešno otkazana.");
        }
        return "rezervacije";
    }

    @PostMapping("/obrisi_rezervaciju")
    public String obrisiRezervaciju(@RequestParam String sifra_rezervacije,
                                    HttpSession session) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        boolean ok = rezervacijaService.obrisiRezervaciju(sifra_rezervacije);
        if (ok) {
            return "redirect:/rezervacije?message=success";
        }
        return "redirect:/rezervacije?message=error";
    }

    @GetMapping("/destinacije/{grad}")
    public String destinacija(@PathVariable String grad,
                              HttpSession session,
                              Model model,
                              @RequestParam(required = false) String message) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        List<Katalog> ponude = rezervacijaService.getAvailableByGrad(grad.toUpperCase());
        model.addAttribute("ponude", ponude);
        model.addAttribute("grad", grad);
        if ("success".equals(message)) {
            model.addAttribute("successMsg", "Rezervacija je uspešno kreirana!");
        }
        return "destinacije/destinacija";
    }

    @PostMapping("/destinacije/{grad}/rezervisi")
    public String rezervisi(@PathVariable String grad,
                            @RequestParam String sifra_kataloga,
                            HttpSession session) {
        if (!authService.isLoggedIn(session)) {
            return "redirect:/login";
        }
        String jmbg = (String) session.getAttribute("JMBG");
        boolean ok = rezervacijaService.kreirajRezervaciju(jmbg, sifra_kataloga);
        if (ok) {
            return "redirect:/destinacije/" + grad + "?message=success";
        }
        return "redirect:/destinacije/" + grad + "?message=error";
    }
}
