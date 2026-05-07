package com.example.travel_agency_web_app.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "katalog")
public class Katalog {

    @Id
    @Column(name = "sifra_kataloga", length = 20)
    private String sifraKataloga;

    @ManyToOne
    @JoinColumn(name = "sifra_hotela")
    private Hotel hotel;

    @Column(name = "sifra_sobe", length = 20)
    private String sifraSobe;

    @Column(name = "datum_polaska")
    private LocalDate datumPolaska;

    @Column(name = "datum_dolaska")
    private LocalDate datumDolaska;

    @Column(name = "cena")
    private Integer cena;

    public Katalog() {}

    public String getSifraKataloga() { return sifraKataloga; }
    public void setSifraKataloga(String sifraKataloga) { this.sifraKataloga = sifraKataloga; }

    public Hotel getHotel() { return hotel; }
    public void setHotel(Hotel hotel) { this.hotel = hotel; }

    public String getSifraSobe() { return sifraSobe; }
    public void setSifraSobe(String sifraSobe) { this.sifraSobe = sifraSobe; }

    public LocalDate getDatumPolaska() { return datumPolaska; }
    public void setDatumPolaska(LocalDate datumPolaska) { this.datumPolaska = datumPolaska; }

    public LocalDate getDatumDolaska() { return datumDolaska; }
    public void setDatumDolaska(LocalDate datumDolaska) { this.datumDolaska = datumDolaska; }

    public Integer getCena() { return cena; }
    public void setCena(Integer cena) { this.cena = cena; }
}
