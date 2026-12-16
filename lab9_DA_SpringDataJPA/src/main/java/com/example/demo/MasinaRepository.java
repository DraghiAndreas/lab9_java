package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * Metodele save (a), deleteById (b), findById (c) si findAll (d) sunt furnizate de JpaRepository.
 * Celelalte metode sunt generate de Spring Data JPA pe baza numelui lor.
 */
@Repository
public interface MasinaRepository extends JpaRepository<Masina, String> {

    // e) numarul de masini cu o anumita marca
    long countByMarca(String marca);

    // f) numarul de masini cu km mai putini decat valoarea data
    long countByKmLessThan(int km);

    // g) masinile cu anul de fabricatie mai mare decat valoarea data
    List<Masina> findByAnFabricatieGreaterThan(int an);
}
