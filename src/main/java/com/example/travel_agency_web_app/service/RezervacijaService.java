package com.example.travel_agency_web_app.service;

import com.example.travel_agency_web_app.model.Katalog;
import com.example.travel_agency_web_app.model.Rezervacija;
import com.example.travel_agency_web_app.repository.KatalogRepository;
import com.example.travel_agency_web_app.repository.RezervacijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RezervacijaService {

    @Autowired
    private RezervacijaRepository rezervacijaRepository;

    @Autowired
    private KatalogRepository katalogRepository;

    public List<Rezervacija> getByJmbg(String jmbg) {
        return rezervacijaRepository.findByJmbg(jmbg);
    }

    public boolean kreirajRezervaciju(String jmbg, String sifraKataloga) {
        String sifraRezervacije = UUID.randomUUID().toString().substring(0, 13);

        Rezervacija r = new Rezervacija(sifraRezervacije, jmbg, sifraKataloga);
        try {
            rezervacijaRepository.save(r);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean obrisiRezervaciju(String sifraRezervacije) {
        try {
            rezervacijaRepository.deleteById(sifraRezervacije);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<Katalog> getAvailableByGrad(String grad) {
        return katalogRepository.findAvailableByGrad(grad);
    }
}
