package lab4;

import lab3.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DemoLab4 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Produs mar = new FructIntreg("Mar Golden", 5.00, 15, 180);
        Produs sucPortocale = new SucFructe("Suc natural portocale", 14.00, 10, 300, TipPreparare.STORS_LA_RECE);
        SmoothieFructe smoothie = new SmoothieFructe("Smoothie capsuni & banana", 18.00, 6, 350,
                TipPreparare.MIXAT_CU_GHEATA, "iaurt grecesc");
        smoothie.adaugaOptiune("seminte de chia");

        SalataDulceFructe salata = new SalataDulceFructe("Salata dulce tropicala", 20.00, 5, 4, "miere");
        salata.adaugaOptiune("nuci coapte");

        Catalog catalog = new Catalog();
        catalog.adaugaProdus(mar);
        catalog.adaugaProdus(sucPortocale);
        catalog.adaugaProdus(smoothie);
        catalog.adaugaProdus(salata);

        catalog.afiseaza();
        System.out.println("\nValoare totala stoc: " + catalog.valoareStoc() + " lei");
        System.out.println("Produse din categoria 'Smoothie': " + catalog.dinCategoria("Smoothie"));

        List<Produs> lista = new ArrayList<>(catalog.getProduse());
        System.out.println("\n=== VERIFICARE CAPACITATI (INTERFETE) ===");
        for (Produs p : lista) {
            System.out.print(p.getDenumire() + " -> ");
            if (p instanceof PreparabilLaComanda prep) {
                System.out.print("[Preparabil: " + prep.timpEstimatMinute() + " min] ");
            }
            if (p instanceof Personalizabil pers) {
                System.out.print("[Personalizabil: " + pers.getOptiuni() + "] ");
            }
            System.out.println();
        }
    }
}