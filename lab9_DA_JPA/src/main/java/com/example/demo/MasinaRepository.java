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

    public void insert(Masina masina) {
        entityManager.persist(masina);
    }

    public void deleteByNr(String nrInmatriculare) {
        Masina masina = findByNr(nrInmatriculare);
        if (masina != null)
            entityManager.remove(masina);
    }

    public Masina findByNr(String nrInmatriculare) {
        return entityManager.find(Masina.class, nrInmatriculare);
    }

    public List<Masina> findAll() {
        return entityManager.createQuery("from Masina", Masina.class).getResultList();
    }

    public long countByMarca(String marca) {
        return entityManager.createQuery("select count(m) from Masina m where m.marca = :marca", Long.class)
                .setParameter("marca", marca)
                .getSingleResult();
    }

    public long countSub100000Km() {
        return entityManager.createQuery("select count(m) from Masina m where m.km < 100000", Long.class)
                .getSingleResult();
    }

    public List<Masina> findMaiNoiDe5Ani(int anCurent) {
        return entityManager.createQuery("from Masina m where m.anFabricatie > :an", Masina.class)
                .setParameter("an", anCurent - 5)
                .getResultList();
    }

    public long countByMarcaStream(String marca) {
        return findAll().stream()
                .filter(m -> m.getMarca().equalsIgnoreCase(marca))
                .count();
    }

    public long countSub100000KmStream() {
        return findAll().stream()
                .filter(m -> m.getKm() < 100000)
                .count();
    }

    public List<Masina> findMaiNoiDe5AniStream(int anCurent) {
        return findAll().stream()
                .filter(m -> m.getAnFabricatie() > anCurent - 5)
                .toList();
    }
}
