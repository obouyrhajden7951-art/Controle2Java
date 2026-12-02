package ma.projet.entities;

public class Moto extends Vehicule {
    private int cylindree; 
    public Moto(int id, String immatriculation, String marque,
                double tarifJournalier, int cylindree) {
        super(id, immatriculation, marque, tarifJournalier);
        this.cylindree = cylindree;
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    @Override
    public double calculerCout(int nbJours) {
        double tarif = tarifJournalier;
        if (cylindree > 500) {
            tarif += 30;
        }
        return tarif * nbJours;
    }

    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.println("Cylindrée : " + cylindree + " cm³");
    }
}
