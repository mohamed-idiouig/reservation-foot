package ma.est.foot.config;

import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public final class Database {
	private static final Properties P = new Properties();
	static {
		try (InputStream in = Database.class.getClassLoader().getResourceAsStream("db.properties")) {
			if (in == null)
				throw new IllegalStateException("db.properties introuvable");
			P.load(in);
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {
			throw new ExceptionInInitializerError(e);
		}
	}

	private Database() {
	}

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(P.getProperty("db.url"), P.getProperty("db.username"),
				P.getProperty("db.password", ""));
	}
}
