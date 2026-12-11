package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.dao.*;
import java.math.BigDecimal;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		try {
			var rd = new ReservationDAO();
			q.setAttribute("reservations", rd.toutes());
			q.setAttribute("terrains", new TerrainDAO().tous());
			q.setAttribute("clients", new ClientDAO().tous());
			q.setAttribute("total", rd.nombreConfirme());
			q.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(q, s);
		} catch (Exception e) {
			throw new ServletException(e);
		}
	}

	protected void doPost(HttpServletRequest q, HttpServletResponse s) throws IOException {
		try {
			BigDecimal prix = new BigDecimal(q.getParameter("prix"));
			if (prix.signum() <= 0)
				throw new IllegalArgumentException("Le prix doit être positif.");
			new TerrainDAO().modifier(Integer.parseInt(q.getParameter("id")), prix,
					"on".equals(q.getParameter("actif")));
		} catch (Exception e) {
			q.getSession().setAttribute("flash", "Modification impossible : " + e.getMessage());
		}
		s.sendRedirect(q.getContextPath() + "/admin");
	}
}
