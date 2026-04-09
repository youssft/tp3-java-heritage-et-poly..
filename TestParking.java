package TP3;

public class TestParking {
    public static void main(String[] args) {

        // ── (a) & (b) Tableau polymorphe ──────────────────────────────────
        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("A-38-90", "Dacia", 4);
        v[1] = new Voiture("A-6-077", "Peugeot", 2);
        v[2] = new Moto("A-1-29", "Yamaha", true);
        v[3] = new Camion("A-26-90", "Mercedes", 12.5);


        // ── (c) Parcours polymorphe ───────────────────────────────────────
        System.out.println("===== Tous les véhicules =====");
        for (Vehicule vehicule : v) {
            vehicule.afficher();
            vehicule.stationner();
            System.out.println("------------------------------");
        }

        // ── (d) Afficher uniquement les Voitures ─────────────────────────
        System.out.println("\n===== Voitures uniquement =====");
        for (Vehicule vehicule : v) {
            if (vehicule instanceof Voiture) {
                vehicule.afficher();
                System.out.println("------------------------------");
            }
        }

        // ── (e) Test du downcasting incorrect ────────────────────────────
        System.out.println("\n===== Test Downcasting =====");

        // Version originale — provoque une ClassCastException car x est une Moto,
        // pas une Voiture. On ne peut pas caster une Moto en Voiture.
        /*
        Vehicule x = new Moto("11C22", "Yamaha", true);
        Voiture v1 = (Voiture) x;          // ❌ ClassCastException ici
        System.out.println("Downcasting réussi !");
        */

        // ── Version corrigée ─────────────────────────────────────────────
        // Option 1 : utiliser instanceof avant de caster
        Vehicule x = new Moto("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Downcasting impossible : x est de type "
                    + x.getClass().getSimpleName() + ", pas une Voiture.");
        }

        // Option 2 : déclarer x directement comme une Voiture
        Vehicule x2 = new Voiture("33E44", "Toyota", 5);
        if (x2 instanceof Voiture) {
            Voiture v2 = (Voiture) x2;
            System.out.println("Downcasting réussi avec une vraie Voiture !");
            v2.afficher();
        }
    }
}
