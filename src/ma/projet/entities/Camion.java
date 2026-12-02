package ma.projet.entities;

public class Camion extends Vehicule {

    private double chargeMaximale;

    public Camion(int id, String immatriculation, String marque,
                  double tarifJournalier, double chargeMaximale) {
        super(id, immatriculation, marque, tarifJournalier);
        this.chargeMaximale = chargeMaximale;
    }

    public double getChargeMaximale() {
        return chargeMaximale;
    }

    public void setChargeMaximale(double chargeMaximale) {
        this.chargeMaximale = chargeMaximale;
    }

    @Override
    public double calculerCout(int nbJours) {
        double tarif = tarifJournalier;
        if (chargeMaximale > 5) {
            tarif += 100;
        }
        return tarif * nbJours;
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.println("Charge maximale : " + chargeMaximale + " tonnes");
    }
}
