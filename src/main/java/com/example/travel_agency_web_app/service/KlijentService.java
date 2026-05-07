package com.example.travel_agency_web_app.service;

import com.example.travel_agency_web_app.model.Klijent;
import com.example.travel_agency_web_app.repository.KlijentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class KlijentService {

    @Autowired
    private KlijentRepository klijentRepository;

    public Optional<Klijent> findByJmbg(String jmbg) {
        return klijentRepository.findById(jmbg);
    }

    public boolean updateKlijent(String jmbg, String adresa, String telefon, String email) {
        Optional<Klijent> optKlijent = klijentRepository.findById(jmbg);
        if (optKlijent.isEmpty()) return false;

        Klijent k = optKlijent.get();

        if (adresa != null && !adresa.isBlank()) {
            k.setAdresaKlijenta(adresa);
        }
        if (telefon != null && !telefon.isBlank()) {
            try {
                k.setBrojTelefona(Integer.parseInt(telefon));
            } catch (NumberFormatException ignored) {}
        }
        if (email != null && !email.isBlank()) {
            k.setEmail(email);
        }

        klijentRepository.save(k);
        return true;
    }
}
