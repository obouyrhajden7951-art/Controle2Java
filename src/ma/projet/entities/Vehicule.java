package ma.projet.entities;

public abstract class   Vehicule implements Identifiable  {
	protected int id;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;
	protected boolean disponible ;
	
    public Vehicule(int id, String immatriculation, String marque, double tarifJournalier) {
        this.id = id;
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.tarifJournalier = tarifJournalier;
        this.disponible = true;
    } 
    
	public double getTarifJournalier() {
		return tarifJournalier;
	}
	
	public abstract double calculerCout(int nbJours);
	
    public void afficherDetails() {
        System.out.println("Identifiant  : " + id);
        System.out.println("Immatriculation : " + immatriculation);
        System.out.println("Marque : " + marque);
        System.out.println("Tarif journalier : " + tarifJournalier + " MAD");
        System.out.println("Disponible : " + (disponible ? "Oui" : "Non"));
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getImmatriculation() {
		return immatriculation;
	}

	public void setImmatriculation(String immatriculation) {
		this.immatriculation = immatriculation;
	}

	public String getMarque() {
		return marque;
	}

	public void setMarque(String marque) {
		this.marque = marque;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public void setTarifJournalier(double tarifJournalier) {
		this.tarifJournalier = tarifJournalier;
	}
}