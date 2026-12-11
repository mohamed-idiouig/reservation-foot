package ma.est.foot.dao;

import ma.est.foot.config.Database;
import ma.est.foot.model.Utilisateur;
import java.sql.*;

public class UtilisateurDAO {
	public record AuthRow(Utilisateur user, String hash) {
	}

	public AuthRow trouver(String email) throws SQLException {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT * FROM utilisateur WHERE email=?")) {
			p.setString(1, email);
			try (ResultSet r = p.executeQuery()) {
				return r.next() ? new AuthRow(
						new Utilisateur(r.getInt("id"), r.getString("nom"), r.getString("email"), r.getString("role")),
						r.getString("mot_de_passe")) : null;
			}
		}
	}

	public void majHash(int id, String hash) throws SQLException {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("UPDATE utilisateur SET mot_de_passe=? WHERE id=?")) {
			p.setString(1, hash);
			p.setInt(2, id);
			p.executeUpdate();
		}
	}
}
