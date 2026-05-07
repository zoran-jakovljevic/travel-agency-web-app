package com.example.travel_agency_web_app.service;

import com.example.travel_agency_web_app.model.Klijent;
import com.example.travel_agency_web_app.repository.KlijentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private KlijentRepository klijentRepository;

    public boolean login(String email, String lozinka, HttpSession session) {
        Optional<Klijent> klijent = klijentRepository.findByEmailAndLozinka(email, lozinka);
        if (klijent.isPresent()) {
            session.setAttribute("JMBG", klijent.get().getJmbg());
            return true;
        }
        return false;
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }

    public boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("JMBG") != null;
    }

    public boolean register(Klijent klijent) {
        try {
            klijentRepository.save(klijent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
