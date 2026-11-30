package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class ZiLaStand {
    // Constantele personale pentru N = 1
    public static final int N = 1;
    public static final int MIN_PRODUSE = 6 + (N % 3);       // 7
    public static final int REDUCERE_COMBO = 10 + (N % 6);   // 11%
    public static final int K_BON_CADOU = 3 + (N % 4);       // 4

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=== DATE PERSONALE STUDENT N = " + N + " ===");
        System.out.println("Minim produse: " + MIN_PRODUSE + " | Reducere combo: "
                + REDUCERE_COMBO + "% | Cadou la fiecare al " + K_BON_CADOU + "-lea bon\n");

        // --- VERIFICARE ETAPA 1: clasa abstracta Produs nu se instantiaza direct ---
        // Exemplu eroare compilator la incercarea new Produs(...):
        // "java: lab3.Produs is abstract; cannot be instantiated"
        try {
            new FructIntreg("", 10, 5, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("[Test validare OK] Exceptie denumire goala: " + e.getMessage());
        }
        try {
            new FructIntreg("Test", -5, 5, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("[Test validare OK] Exceptie pret negativ: " + e.getMessage());
        }

        // --- ETAPA 3: Crearea produselor din stand ---
        FructIntreg mar = new FructIntreg("Mar Golden", 5.00, 15, 180);
        FructIntreg banana = new FructIntreg("Banana", 6.00, 12, 160);
        FructIntreg portocala = new FructIntreg("Portocala dulce", 7.00, 10, 230); // id = 3!

        SucFructe sucPortocale = new SucFructe("Suc natural portocale", 14.00, 10, 300, TipPreparare.STORS_LA_RECE);
        SucFructe sucAnanas = new SucFructe("Suc ananas & mango", 16.00, 8, 400, TipPreparare.PRESAT_LENT);
        SmoothieFructe smoothieCapsuni = new SmoothieFructe("Smoothie capsuni & banana", 18.00, 6, 350,
                TipPreparare.MIXAT_CU_GHEATA, "iaurt grecesc");

        SalataDulceFructe salataTropicala = new SalataDulceFructe("Salata dulce tropicala", 20.00, 5, 4, "miere si cocos");
        SalataDulceFructe salataSezon = new SalataDulceFructe("Salata dulce de sezon", 17.00, 2, 3, "scortisoara");

        System.out.println("\n[Test ID OK] ID-ul celui de-al treilea produs (Portocala): " + portocala.getId());

        List<Produs> catalog = List.of(mar, banana, portocala, sucPortocale,
                sucAnanas, smoothieCapsuni, salataTropicala, salataSezon);

        System.out.println("\n=== CATALOGUL STANDULUI (" + catalog.size() + " produse) ===");
        for (Produs p : catalog) {
            System.out.println(p);
        }

        // --- EXPERIMENT BIGDECIMAL ---
        System.out.println("\n=== EXPERIMENT BIGDECIMAL ===");
        double s = 0;
        for (int i = 0; i < 10; i++) s += 0.10;
        System.out.println("double s = " + s);

        BigDecimal b = BigDecimal.ZERO;
        for (int i = 0; i < 10; i++) b = b.add(new BigDecimal("0.10"));
        System.out.println("BigDecimal b = " + b);

        // --- DEMONSTRATIA AGREGARII MENIURI ---
        System.out.println("\n=== DEMONSTRATIE AGREGARE MENIURI ===");
        Meniu meniuDimineata = new Meniu("Meniul Diminetii");
        meniuDimineata.adaugaProdus(sucPortocale);
        meniuDimineata.adaugaProdus(banana);

        Meniu meniuZilei = new Meniu("Meniul Zilei");
        meniuZilei.adaugaProdus(sucPortocale);
        meniuZilei.adaugaProdus(salataTropicala);

        System.out.println("1) Initial (sucPortocale in ambele meniuri):");
        meniuDimineata.afiseaza();
        meniuZilei.afiseaza();

        sucPortocale.setPretBaza(15.00);
        System.out.println("2) Dupa modificarea pretului la sucPortocale (15.00 lei):");
        meniuDimineata.afiseaza();
        meniuZilei.afiseaza();

        meniuDimineata = null;
        System.out.println("3) Dupa meniuDimineata = null, produsul exista in continuare: " + sucPortocale);

        // --- MENIU COMBO ---
        MeniuCombo comboEnergiaZilei = new MeniuCombo("Combo Energia Zilei",
                List.of(sucPortocale, salataTropicala, banana));
        System.out.println("\n=== MENIU COMBO ===");
        System.out.println(comboEnergiaZilei);

        // --- SIMULAREA UNEI ZILE LA STAND (5 COMENZI) ---
        System.out.println("\n=== SIMULARE ZI LA STAND (5 COMENZI) ===\n");
        List<Bon> bonuriEmise = new ArrayList<>();

        Comanda c1 = new Comanda();
        c1.adauga(mar, 2);
        c1.adauga(mar, 1);
        c1.adauga(banana, 2);
        Bon b1 = new Bon(c1);
        b1.tipareste();
        bonuriEmise.add(b1);

        Comanda c2 = new Comanda();
        c2.adauga(sucPortocale, 2);
        c2.adauga(smoothieCapsuni, 1);
        Bon b2 = new Bon(c2);
        b2.tipareste();
        bonuriEmise.add(b2);

        Comanda c3 = new Comanda();
        c3.adauga(comboEnergiaZilei, 1);
        c3.adauga(salataSezon, 5);
        c3.adauga(salataSezon, 1);
        Bon b3 = new Bon(c3);
        b3.tipareste();
        bonuriEmise.add(b3);

        Comanda c4 = new Comanda();
        c4.adauga(sucAnanas, 2);
        c4.adauga(portocala, 3);
        Bon b4 = new Bon(c4);
        b4.tipareste();
        bonuriEmise.add(b4);

        Comanda c5 = new Comanda();
        c5.adauga(salataSezon, 1);
        MeniuCombo comboSezon = new MeniuCombo("Combo Sezon", List.of(salataSezon, mar));
        c5.adauga(comboSezon, 1);
        c5.adauga(smoothieCapsuni, 1);
        Bon b5 = new Bon(c5);
        b5.tipareste();
        bonuriEmise.add(b5);

        // --- RAPORT DE INCHIDERE A ZILEI ---
        BigDecimal incasariTotale = BigDecimal.ZERO;
        Map<String, Integer> vanzariPeProdus = new LinkedHashMap<>();

        for (Bon bon : bonuriEmise) {
            incasariTotale = incasariTotale.add(bon.getComanda().calculeazaTotal());
            for (LinieComanda linie : bon.getComanda().getLinii()) {
                String nume = linie.getProdus().getDenumire();
                vanzariPeProdus.put(nume, vanzariPeProdus.getOrDefault(nume, 0) + linie.getCantitate());
            }
        }

        String celMaiVandut = "-";
        int maxVandute = 0;
        for (Map.Entry<String, Integer> entry : vanzariPeProdus.entrySet()) {
            if (entry.getValue() > maxVandute) {
                maxVandute = entry.getValue();
                celMaiVandut = entry.getKey() + " (" + maxVandute + " buc.)";
            }
        }

        System.out.println("==========================================");
        System.out.println("        RAPORT INCHIDERE ZI STAND         ");
        System.out.println("==========================================");
        System.out.println("Numar total bonuri emise: " + bonuriEmise.size());
        System.out.printf("Incasari totale:          %.2f lei%n",
                incasariTotale.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Produsul cel mai vandut:  " + celMaiVandut);
        System.out.println("\nStoc ramas pe fiecare produs:");
        for (Produs p : catalog) {
            System.out.printf("  - %-28s : %d buc.%n", p.getDenumire(), p.getStoc());
        }
        System.out.println("==========================================");
    }
}