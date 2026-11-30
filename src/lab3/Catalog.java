package lab3;

import lab3.Produs;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Catalog {
    private final List<Produs> produse = new ArrayList<>();

    public void adaugaProdus(Produs produs) {
        if (produs != null) {
            produse.add(produs);
        }
    }

    public List<Produs> getProduse() {
        return Collections.unmodifiableList(produse);
    }

    public void afiseaza() {
        System.out.println("=== CATALOG STAND ===");
        for (Produs p : produse) {
            System.out.printf("Categorie: %-16s | %-28s | Baza: %6.2f lei | Final: %6.2f lei | Stoc: %d%n",
                    p.categorie(), p.getDenumire(), p.getPretBaza(), p.pretFinal(), p.getStoc());
        }
    }

    public BigDecimal valoareStoc() {
        BigDecimal total = BigDecimal.ZERO;
        for (Produs p : produse) {
            BigDecimal pret = BigDecimal.valueOf(p.pretFinal());
            BigDecimal stoc = BigDecimal.valueOf(p.getStoc());
            total = total.add(pret.multiply(stoc));
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public List<Produs> dinCategoria(String categorie) {
        List<Produs> rezultate = new ArrayList<>();
        if (categorie == null) {
            return rezultate;
        }
        for (Produs p : produse) {
            if (p.categorie().equalsIgnoreCase(categorie.trim())) {
                rezultate.add(p);
            }
        }
        return rezultate;
    }
}