package ma.projet.entities;

public class Client {
	private int id;
	private String nom;
	private String email;
	private String telephone;
	
	public Client(int id, String nom, String email, String telephone) {
		super();
		this.id = id;
		this.nom = nom;
		this.email = email;
		this.telephone = telephone;
	}

	@Override
	public String toString() {
		return "Client [id=" + id + ", nom=" + nom + ", email=" + email + ", telephone=" + telephone + "]";
	}

}
