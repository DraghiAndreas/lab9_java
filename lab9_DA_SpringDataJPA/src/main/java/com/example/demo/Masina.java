package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "masini")
public class Masina {

    @Id
    private String nrInmatriculare;
    private String marca;
    private int anFabricatie;
    private String culoare;
    private int km;

    public Masina() {
    }

    public Masina(String nrInmatriculare, String marca, int anFabricatie, String culoare, int km) {
        this.nrInmatriculare = nrInmatriculare;
        this.marca = marca;
        this.anFabricatie = anFabricatie;
        this.culoare = culoare;
        this.km = km;
    }

    public String getNrInmatriculare() { return nrInmatriculare; }
    public void setNrInmatriculare(String nrInmatriculare) { this.nrInmatriculare = nrInmatriculare; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public int getAnFabricatie() { return anFabricatie; }
    public void setAnFabricatie(int anFabricatie) { this.anFabricatie = anFabricatie; }
    public String getCuloare() { return culoare; }
    public void setCuloare(String culoare) { this.culoare = culoare; }
    public int getKm() { return km; }
    public void setKm(int km) { this.km = km; }

    @Override
    public String toString() {
        return "Masina [nrInmatriculare=" + nrInmatriculare + ", marca=" + marca + ", anFabricatie=" + anFabricatie
                + ", culoare=" + culoare + ", km=" + km + "]";
    }
}
