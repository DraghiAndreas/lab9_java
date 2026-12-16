package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
@Transactional
public class MasinaRepository {

    @PersistenceContext
    EntityManager entityManager;

    // a) adaugarea unei masini
    public void insert(Masina masina) {
        entityManager.persist(masina);
    }

    // b) stergerea unei masini dupa numarul de inmatriculare
    public void deleteByNr(String nrInmatriculare) {
        Masina masina = findByNr(nrInmatriculare);
        if (masina != null)
            entityManager.remove(masina);
    }

    // c) cautarea unei masini dupa numarul de inmatriculare
    public Masina findByNr(String nrInmatriculare) {
        return entityManager.find(Masina.class, nrInmatriculare);
    }

    // d) lista tuturor masinilor
    public List<Masina> findAll() {
        return entityManager.createQuery("from Masina", Masina.class).getResultList();
    }

    // e) numarul de masini cu o anumita marca
    public long countByMarca(String marca) {
        return entityManager.createQuery("select count(m) from Masina m where m.marca = :marca", Long.class)
                .setParameter("marca", marca)
                .getSingleResult();
    }

    // f) numarul de masini cu mai putin de 100 000 km
    public long countSub100000Km() {
        return entityManager.createQuery("select count(m) from Masina m where m.km < 100000", Long.class)
                .getSingleResult();
    }

    // g) masinile mai noi de 5 ani (an de fabricatie mai mare decat anul curent - 5)
    public List<Masina> findMaiNoiDe5Ani(int anCurent) {
        return entityManager.createQuery("from Masina m where m.anFabricatie > :an", Masina.class)
                .setParameter("an", anCurent - 5)
                .getResultList();
    }
}
