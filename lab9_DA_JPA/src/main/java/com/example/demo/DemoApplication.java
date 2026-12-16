package com.example.demo;

import java.time.Year;
import java.util.List;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    MasinaRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // d) toate masinile
        afiseazaLista("d) Toate masinile din baza de date:", repository.findAll());

        // c) cautare dupa numarul de inmatriculare
        Masina gasita = repository.findByNr("BV-01-ABC");
        System.out.println("c) Masina cu numarul BV-01-ABC: " + gasita);
        logger.info("c) Masina cu numarul BV-01-ABC: {}", gasita);

        // a) adaugare masina
        Masina noua = new Masina("TM-77-MNO", "Renault", 2024, "verde", 15000);
        repository.insert(noua);
        System.out.println("a) S-a adaugat masina: " + noua);
        logger.info("a) S-a adaugat masina: {}", noua);
        afiseazaLista("Masinile dupa adaugare:", repository.findAll());

        // b) stergere dupa numarul de inmatriculare
        repository.deleteByNr("BV-22-XYZ");
        System.out.println("b) S-a sters masina cu numarul BV-22-XYZ");
        logger.info("b) S-a sters masina cu numarul BV-22-XYZ");
        afiseazaLista("Masinile dupa stergere:", repository.findAll());

        // e) numarul de masini de o anumita marca, citita de la tastatura
        Scanner scanner = new Scanner(System.in);
        System.out.print("e) Introduceti marca: ");
        String marca = scanner.nextLine().trim();
        long nrMarca = repository.countByMarca(marca);
        System.out.println("e) Numarul de masini cu marca " + marca + ": " + nrMarca);
        logger.info("e) Numarul de masini cu marca {}: {}", marca, nrMarca);

        // f) numarul de masini cu sub 100 000 km
        long nrSub100000 = repository.countSub100000Km();
        System.out.println("f) Numarul de masini cu sub 100 000 km: " + nrSub100000);
        logger.info("f) Numarul de masini cu sub 100 000 km: {}", nrSub100000);

        // g) masinile mai noi de 5 ani
        afiseazaLista("g) Masinile mai noi de 5 ani:", repository.findMaiNoiDe5Ani(Year.now().getValue()));
    }

    private void afiseazaLista(String titlu, List<Masina> masini) {
        System.out.println(titlu);
        masini.forEach(System.out::println);
        logger.info(titlu);
        masini.forEach(m -> logger.info("{}", m));
    }
}
