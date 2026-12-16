package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MasinaRepository extends JpaRepository<Masina, String> {

    long countByMarca(String marca);

    long countByKmLessThan(int km);

    List<Masina> findByAnFabricatieGreaterThan(int an);
}
