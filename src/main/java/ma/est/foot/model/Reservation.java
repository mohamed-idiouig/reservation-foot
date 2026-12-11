package ma.est.foot.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {
	private int id;
	private String terrainNom, clientNom, telephone, statut;
	private LocalDate date;
	private LocalTime heure;
	private BigDecimal prix;

	public Reservation(int id, String terrainNom, String clientNom, String telephone, LocalDate date, LocalTime heure,
			BigDecimal prix, String statut) {
		this.id = id;
		this.terrainNom = terrainNom;
		this.clientNom = clientNom;
		this.telephone = telephone;
		this.date = date;
		this.heure = heure;
		this.prix = prix;
		this.statut = statut;
	}

	public int getId() {
		return id;
	}

	public String getTerrainNom() {
		return terrainNom;
	}

	public String getClientNom() {
		return clientNom;
	}

	public String getTelephone() {
		return telephone;
	}

	public LocalDate getDate() {
		return date;
	}

	public LocalTime getHeure() {
		return heure;
	}

	public BigDecimal getPrix() {
		return prix;
	}

	public String getStatut() {
		return statut;
	}
}
