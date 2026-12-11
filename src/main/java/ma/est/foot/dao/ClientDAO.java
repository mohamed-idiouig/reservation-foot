package ma.est.foot.dao;

import ma.est.foot.config.Database;
import ma.est.foot.model.Client;
import java.sql.*;
import java.util.*;

public class ClientDAO {
	public int creer(Connection c, String nom, String prenom, String tel, String email) throws SQLException {
		try (PreparedStatement p = c.prepareStatement("INSERT INTO client(nom,prenom,telephone,email) VALUES(?,?,?,?)",
				Statement.RETURN_GENERATED_KEYS)) {
			p.setString(1, nom);
			p.setString(2, prenom);
			p.setString(3, tel);
			p.setString(4, email.isBlank() ? null : email);
			p.executeUpdate();
			try (ResultSet r = p.getGeneratedKeys()) {
				r.next();
				return r.getInt(1);
			}
		}
	}

	public List<Client> tous() throws SQLException {
		List<Client> out = new ArrayList<>();
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT * FROM client ORDER BY nom,prenom");
				ResultSet r = p.executeQuery()) {
			while (r.next())
				out.add(new Client(r.getInt("id"), r.getString("nom"), r.getString("prenom"), r.getString("telephone"),
						r.getString("email")));
		}
		return out;
	}
}
