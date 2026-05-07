package com.example.travel_agency_web_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "klijent")
public class Klijent {

    @Id
    @Column(name = "JMBG", length = 20)
    private String jmbg;

    @Column(name = "ime_klijenta", length = 20)
    private String imeKlijenta;

    @Column(name = "prezime_klijenta", length = 20)
    private String prezimeKlijenta;

    @Column(name = "adresa_klijenta", length = 50)
    private String adresaKlijenta;

    @Column(name = "broj_telefona")
    private Integer brojTelefona;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "lozinka", length = 50, nullable = false)
    private String lozinka;

    public Klijent() {}

    public String getJmbg() { return jmbg; }
    public void setJmbg(String jmbg) { this.jmbg = jmbg; }

    public String getImeKlijenta() { return imeKlijenta; }
    public void setImeKlijenta(String imeKlijenta) { this.imeKlijenta = imeKlijenta; }

    public String getPrezimeKlijenta() { return prezimeKlijenta; }
    public void setPrezimeKlijenta(String prezimeKlijenta) { this.prezimeKlijenta = prezimeKlijenta; }

    public String getAdresaKlijenta() { return adresaKlijenta; }
    public void setAdresaKlijenta(String adresaKlijenta) { this.adresaKlijenta = adresaKlijenta; }

    public Integer getBrojTelefona() { return brojTelefona; }
    public void setBrojTelefona(Integer brojTelefona) { this.brojTelefona = brojTelefona; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLozinka() { return lozinka; }
    public void setLozinka(String lozinka) { this.lozinka = lozinka; }
}
