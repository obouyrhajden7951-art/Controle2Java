package ma.projet.entities;

public class Voiture extends Vehicule {

    private int nbPlaces;

    public Voiture(int id, String immatriculation, String marque,
                   double tarifJournalier, int nbPlaces) {
        super(id, immatriculation, marque, tarifJournalier);
        this.nbPlaces = nbPlaces;
    }

    public int getNbPlaces() {
        return nbPlaces;
    }

    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }

    @Override
    public double calculerCout(int nbJours) {
        double tarif = tarifJournalier;
        if (nbPlaces > 5) {
            tarif += 50;
        }
        return tarif * nbJours;
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.println("nbPlaces : " + nbPlaces);
    }
}