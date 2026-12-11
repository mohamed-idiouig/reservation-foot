package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.time.*;
import ma.est.foot.dao.TerrainDAO;
import ma.est.foot.service.ReservationService;

@WebServlet("/recap")
public class RecapServlet extends HttpServlet {
	protected void doPost(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		try {
			int id = Integer.parseInt(q.getParameter("terrain"));
			LocalDate d = LocalDate.parse(q.getParameter("date"));
			LocalTime h = LocalTime.parse(q.getParameter("heure"));
			var t = new TerrainDAO().parId(id);
			if (t == null || d.isBefore(LocalDate.now(ZoneId.of("Africa/Casablanca"))) || h.getHour() < 9
					|| h.getHour() > 22 || h.getMinute() != 0
					|| !new ReservationService().disponibles(id, d).contains(h))
				throw new Exception();
			HttpSession se = q.getSession();
			se.setAttribute("terrainId", id);
			se.setAttribute("date", d.toString());
			se.setAttribute("heure", h.toString());
			q.setAttribute("terrain", t);
			q.setAttribute("date", d);
			q.setAttribute("heure", h);
			q.getRequestDispatcher("/WEB-INF/views/recap.jsp").forward(q, s);
		} catch (Exception e) {
			s.sendError(400, "Sélection invalide. Recommencez la réservation.");
		}
	}
}
