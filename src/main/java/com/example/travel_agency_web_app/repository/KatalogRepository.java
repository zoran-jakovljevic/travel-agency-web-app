package com.example.travel_agency_web_app.repository;

import com.example.travel_agency_web_app.model.Katalog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KatalogRepository extends JpaRepository<Katalog, String> {

    @Query("SELECT k FROM Katalog k WHERE k.sifraKataloga NOT IN " +
           "(SELECT r.sifraKataloga FROM Rezervacija r) " +
           "AND UPPER(k.hotel.grad) = UPPER(:grad)")
    List<Katalog> findAvailableByGrad(@Param("grad") String grad);
}
