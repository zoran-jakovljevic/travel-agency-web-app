package com.example.travel_agency_web_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rezervacija")
public class Rezervacija {

    @Id
    @Column(name = "sifra_rezervacije", length = 20)
    private String sifraRezervacije;

    @Column(name = "JMBG", length = 20)
    private String jmbg;

    @Column(name = "sifra_kataloga", length = 20)
    private String sifraKataloga;

    public Rezervacija() {}

    public Rezervacija(String sifraRezervacije, String jmbg, String sifraKataloga) {
        this.sifraRezervacije = sifraRezervacije;
        this.jmbg = jmbg;
        this.sifraKataloga = sifraKataloga;
    }

    public String getSifraRezervacije() { return sifraRezervacije; }
    public void setSifraRezervacije(String sifraRezervacije) { this.sifraRezervacije = sifraRezervacije; }

    public String getJmbg() { return jmbg; }
    public void setJmbg(String jmbg) { this.jmbg = jmbg; }

    public String getSifraKataloga() { return sifraKataloga; }
    public void setSifraKataloga(String sifraKataloga) { this.sifraKataloga = sifraKataloga; }
}
