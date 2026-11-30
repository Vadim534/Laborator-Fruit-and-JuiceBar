package lab3;

import lab3.PreparabilLaComanda;

public class FructIntreg extends Produs implements PreparabilLaComanda {
    private final int gramajGrame;

    public FructIntreg(String denumire, double pretBaza, int stoc, int gramajGrame) {
        super(denumire, pretBaza, stoc);
        if (gramajGrame <= 0) {
            throw new IllegalArgumentException("Gramajul trebuie sa fie pozitiv.");
        }
        this.gramajGrame = gramajGrame;
    }

    public int getGramajGrame() {
        return gramajGrame;
    }

    @Override
    public String categorie() {
        return "Fructe intregi";
    }

    @Override
    public double pretFinal() {
        double adaos = (gramajGrame > 200) ? 1.50 : 0.0;
        return pretBaza + adaos;
    }

    @Override
    public String instructiuniPreparare() {
        return "Se spala si se portioneaza la cerere";
    }

    @Override
    public int timpEstimatMinute() {
        return 1;
    }

    @Override
    public String toString() {
        return super.toString() + " [Fruct intreg: " + gramajGrame + "g]";
    }
}
