package ma.est.foot.model;

public class Client {
	private int id;
	private String nom, prenom, telephone, email;

	public Client(int id, String nom, String prenom, String telephone, String email) {
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.telephone = telephone;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public String getNom() {
		return nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public String getTelephone() {
		return telephone;
	}

	public String getEmail() {
		return email;
	}
}
