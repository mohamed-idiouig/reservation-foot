package ma.est.foot.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.time.*;
import ma.est.foot.service.ReservationService;
import ma.est.foot.dao.TerrainDAO;

@WebServlet("/confirm")
public class ConfirmBookingServlet extends HttpServlet {
	protected void doPost(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
		HttpSession se = q.getSession(false);
		try {
			if (se == null || se.getAttribute("terrainId") == null)
				throw new IllegalArgumentException("Session expirée.");
			int id = (int) se.getAttribute("terrainId");
			LocalDate d = LocalDate.parse((String) se.getAttribute("date"));
			LocalTime h = LocalTime.parse((String) se.getAttribute("heure"));
			int reservation = new ReservationService().confirmer(id, d, h, q.getParameter("nom"),
					q.getParameter("prenom"), q.getParameter("telephone"), q.getParameter("email"));
			q.setAttribute("reservationId", reservation);
			q.setAttribute("terrain", new TerrainDAO().parId(id));
			q.setAttribute("date", d);
			q.setAttribute("heure", h);
			se.removeAttribute("terrainId");
			se.removeAttribute("date");
			se.removeAttribute("heure");
			q.getRequestDispatcher("/WEB-INF/views/confirmation.jsp").forward(q, s);
		} catch (Exception e) {
			q.setAttribute("error",
					e.getMessage() == null ? "Impossible de confirmer la réservation." : e.getMessage());
			try {
				q.setAttribute("terrain", new TerrainDAO().parId((int) se.getAttribute("terrainId")));
			} catch (Exception ignored) {
			}
			q.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(q, s);
		}
	}
}
