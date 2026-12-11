package ma.est.foot.dao;

import ma.est.foot.config.Database;
import ma.est.foot.model.Terrain;
import java.sql.*;
import java.util.*;

public class TerrainDAO {
	private Terrain map(ResultSet r) throws SQLException {
		return new Terrain(r.getInt("id"), r.getString("nom"), r.getString("type_surface"), r.getInt("capacite"),
				r.getBigDecimal("prix_heure"), r.getString("image_url"), r.getBoolean("actif"));
	}

	public List<Terrain> actifs() throws SQLException {
		List<Terrain> a = new ArrayList<>();
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT * FROM terrain WHERE actif=1 ORDER BY id");
				ResultSet r = p.executeQuery()) {
			while (r.next())
				a.add(map(r));
		}
		return a;
	}

	public List<Terrain> tous() throws SQLException {
		List<Terrain> a = new ArrayList<>();
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT * FROM terrain ORDER BY id");
				ResultSet r = p.executeQuery()) {
			while (r.next())
				a.add(map(r));
		}
		return a;
	}

	public Terrain parId(int id) throws SQLException {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT * FROM terrain WHERE id=? AND actif=1")) {
			p.setInt(1, id);
			try (ResultSet r = p.executeQuery()) {
				return r.next() ? map(r) : null;
			}
		}
	}

	public void modifier(int id, java.math.BigDecimal prix, boolean actif) throws SQLException {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("UPDATE terrain SET prix_heure=?,actif=? WHERE id=?")) {
			p.setBigDecimal(1, prix);
			p.setBoolean(2, actif);
			p.setInt(3, id);
			p.executeUpdate();
		}
	}
}
