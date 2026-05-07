package com.example.travel_agency_web_app.repository;

import com.example.travel_agency_web_app.model.Klijent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KlijentRepository extends JpaRepository<Klijent, String> {
    Optional<Klijent> findByEmailAndLozinka(String email, String lozinka);
}
