package com.example.travel_agency_web_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "hotel")
public class Hotel {

    @Id
    @Column(name = "sifra_hotela", length = 20)
    private String sifraHotela;

    @Column(name = "naziv_hotela", length = 20)
    private String nazivHotela;

    @Column(name = "grad", length = 20)
    private String grad;

    @Column(name = "adresa_hotela", length = 50)
    private String adresaHotela;

    @Column(name = "kontakt")
    private Integer kontakt;

    @Column(name = "ocena")
    private Integer ocena;

    public Hotel() {}

    public String getSifraHotela() { return sifraHotela; }
    public void setSifraHotela(String sifraHotela) { this.sifraHotela = sifraHotela; }

    public String getNazivHotela() { return nazivHotela; }
    public void setNazivHotela(String nazivHotela) { this.nazivHotela = nazivHotela; }

    public String getGrad() { return grad; }
    public void setGrad(String grad) { this.grad = grad; }

    public String getAdresaHotela() { return adresaHotela; }
    public void setAdresaHotela(String adresaHotela) { this.adresaHotela = adresaHotela; }

    public Integer getKontakt() { return kontakt; }
    public void setKontakt(Integer kontakt) { this.kontakt = kontakt; }

    public Integer getOcena() { return ocena; }
    public void setOcena(Integer ocena) { this.ocena = ocena; }
}
