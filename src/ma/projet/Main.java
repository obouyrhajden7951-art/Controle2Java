package ma.projet;

import ma.projet.entities.Camion;
import ma.projet.entities.Moto;
import ma.projet.entities.Vehicule;
import ma.projet.entities.Voiture;

public class Main {
    public static void main(String[] args) {

        Vehicule[] vehicules = {
            new Voiture(1, "A-1234-B", "Dacia", 300, 7),
            new Moto(2, "C-5678-D", "Yamaha", 200, 650),
            new Camion(3, "E-9012-F", "EEEE", 800, 12)
        };

        int nbJours = 5;

        for (Vehicule v : vehicules) {
            System.out.println(v.getMarque() + " (" + v.getImmatriculation() + ")"
                    + " : " + v.calculerCout(nbJours) + " DH pour " + nbJours + " jours");
        }
    }
}
