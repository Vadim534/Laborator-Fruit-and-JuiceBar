package lab3;

import lab3.Personalizabil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SalataDulceFructe extends Produs implements Personalizabil {
    private final int numarFructe;
    private final String topping;
    private final List<String> optiuni = new ArrayList<>();

    public SalataDulceFructe(String denumire, double pretBaza, int stoc, int numarFructe, String topping) {
        super(denumire, pretBaza, stoc);
        if (numarFructe < 2) {
            throw new IllegalArgumentException("O salata dulce contine cel putin 2 fructe.");
        }
        this.numarFructe = numarFructe;
        this.topping = (topping == null || topping.isBlank()) ? "fara topping" : topping.trim();
    }

    public int getNumarFructe() {
        return numarFructe;
    }

    public String getTopping() {
        return topping;
    }

    @Override
    public String categorie() {
        return "Salate dulci";
    }

    @Override
    public double pretFinal() {
        // 1.00 leu suplimentar pentru fiecare fruct peste 3 fructe incluse
        double extraFructe = Math.max(0, numarFructe - 3) * 1.00;
        return pretBaza + extraFructe;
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
        return super.toString() + " [Salata dulce: " + numarFructe + " fructe, topping: " + topping
                + ", optiuni: " + optiuni + "]";
    }
}