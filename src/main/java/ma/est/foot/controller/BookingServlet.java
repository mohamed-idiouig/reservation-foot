package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import ma.est.foot.dao.TerrainDAO;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {
	protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		try {
			int id = Integer.parseInt(q.getParameter("terrain"));
			var t = new TerrainDAO().parId(id);
			if (t == null) {
				s.sendError(404);
				return;
			}
			q.setAttribute("terrain", t);
			q.setAttribute("minDate", java.time.LocalDate.now(java.time.ZoneId.of("Africa/Casablanca")));
			q.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(q, s);
		} catch (Exception e) {
			s.sendError(400, "Terrain invalide");
		}
	}
}
