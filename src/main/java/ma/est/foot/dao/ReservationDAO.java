package ma.est.foot.dao;

import ma.est.foot.config.Database;
import ma.est.foot.model.Reservation;
import java.sql.*;
import java.time.*;
import java.util.*;
import java.math.BigDecimal;

public class ReservationDAO {
	public List<LocalTime> heuresOccupees(int terrain, LocalDate date) throws SQLException {
		List<LocalTime> a = new ArrayList<>();
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement(
						"SELECT heure_debut FROM reservation WHERE terrain_id=? AND date_reservation=? AND statut='CONFIRMEE'")) {
			p.setInt(1, terrain);
			p.setDate(2, java.sql.Date.valueOf(date));
			try (ResultSet r = p.executeQuery()) {
				while (r.next())
					a.add(r.getTime(1).toLocalTime());
			}
		}
		return a;
	}

	public int creerReservation(int terrain, int client, LocalDate date, LocalTime heure, BigDecimal prix)
			throws SQLException {
		try (Connection c = Database.getConnection()) {
			c.setAutoCommit(false);
			try {
				try (PreparedStatement p = c.prepareStatement(
						"INSERT INTO reservation(terrain_id,client_id,date_reservation,heure_debut,prix_total,statut) VALUES(?,?,?,?,?,'CONFIRMEE')",
						Statement.RETURN_GENERATED_KEYS)) {
					p.setInt(1, terrain);
					p.setInt(2, client);
					p.setDate(3, java.sql.Date.valueOf(date));
					p.setTime(4, Time.valueOf(heure));
					p.setBigDecimal(5, prix);
					p.executeUpdate();
					try (ResultSet k = p.getGeneratedKeys()) {
						if (k.next()) {
							int id = k.getInt(1);
							c.commit();
							return id;
						}
					}
				}
				throw new SQLException("Impossible de récupérer le numéro de réservation.");
			} catch (SQLException e) {
				c.rollback();
				throw e;
			} finally {
				c.setAutoCommit(true);
			}
		}
	}

	public List<Reservation> toutes() throws SQLException {
		List<Reservation> a = new ArrayList<>();
		String q = "SELECT r.id,t.nom,c.nom AS cn,c.prenom,c.telephone,r.date_reservation,r.heure_debut,r.prix_total,r.statut FROM reservation r JOIN terrain t ON t.id=r.terrain_id JOIN client c ON c.id=r.client_id ORDER BY r.date_reservation DESC,r.heure_debut DESC";
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement(q);
				ResultSet r = p.executeQuery()) {
			while (r.next())
				a.add(new Reservation(r.getInt(1), r.getString(2), r.getString(3) + " " + r.getString(4),
						r.getString(5), r.getDate(6).toLocalDate(), r.getTime(7).toLocalTime(), r.getBigDecimal(8),
						r.getString(9)));
		}
		return a;
	}

	public void annuler(int id) throws SQLException {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement(
						"UPDATE reservation SET statut='ANNULEE' WHERE id=? AND statut='CONFIRMEE'")) {
			p.setInt(1, id);
			p.executeUpdate();
		}
	}

	public int nombreConfirme() throws SQLException {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT COUNT(*) FROM reservation WHERE statut='CONFIRMEE'");
				ResultSet r = p.executeQuery()) {
			r.next();
			return r.getInt(1);
		}
	}
}
