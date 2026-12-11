package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.dao.TerrainDAO;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		try {
			q.setAttribute("terrains", new TerrainDAO().actifs());
			q.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(q, s);
		} catch (Exception e) {
			throw new ServletException("Base MySQL indisponible. Vérifiez XAMPP et db.properties.", e);
		}
	}
}
