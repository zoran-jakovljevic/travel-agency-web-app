package com.example.travel_agency_web_app.repository;

import com.example.travel_agency_web_app.model.Rezervacija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RezervacijaRepository extends JpaRepository<Rezervacija, String> {
    List<Rezervacija> findByJmbg(String jmbg);
}
