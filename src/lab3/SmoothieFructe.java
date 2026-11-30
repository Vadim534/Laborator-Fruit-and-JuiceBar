package lab3;

import lab3.Personalizabil;
import lab3.PreparabilLaComanda;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SmoothieFructe extends SucFructe implements PreparabilLaComanda, Personalizabil {
    private final String baza;
    private final List<String> optiuni = new ArrayList<>();

    public SmoothieFructe(String denumire, double pretBaza, int stoc, int volumMl,
                          TipPreparare tipPreparare, String baza) {
        super(denumire, pretBaza, stoc, volumMl, tipPreparare);
        if (baza == null || baza.isBlank()) {
            throw new IllegalArgumentException("Baza smoothie-ului nu poate fi goala.");
        }
        this.baza = baza.trim();
    }

    public String getBaza() {
        return baza;
    }

    @Override
    public String categorie() {
        return "Smoothie";
    }

    @Override
    public double pretFinal() {
        return super.pretFinal() + 3.00;
    }

    @Override
    public String instructiuniPreparare() {
        return "Se mixeaza fructele cu baza de " + baza + " (" + tipPreparare + ")";
    }

    @Override
    public int timpEstimatMinute() {
        return 4;
    }

    @Override
    public void adaugaOptiune(String optiune) {
        if (optiune != null && !optiune.isBlank()) {
            optiuni.add(optiune.trim());
        }
    }

    @Override
    public List<String> getOptiuni() {
        return Collections.unmodifiableList(optiuni);
    }

    @Override
    public String toString() {
        return super.toString() + " -> Smoothie (baza: " + baza + ", optiuni: " + optiuni + ")";
    }
}